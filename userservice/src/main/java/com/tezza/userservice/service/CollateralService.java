package com.tezza.userservice.service;

import com.tezza.userservice.criteria.CollateralCriteria;
import com.tezza.userservice.dao.CollateralDao;
import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dto.CollateralDTO;
import com.tezza.userservice.dto.CollateralRequestDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.integration.dynamics.response.CollateralResponseBuilder;
import com.tezza.userservice.mapper.CollateralMapper;
import com.tezza.userservice.mapper.UserMapper;
import com.tezza.userservice.model.Collateral;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.specification.CollateralSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CollateralService {
    private static final Logger log = LoggerFactory.getLogger(CollateralService.class);

    private final UserDao userDao;
    private final UserMapper userMapper;
    private final CollateralDao collateralDao;
    private final CollateralMapper collateralMapper;
    private final CollateralResponseBuilder collateralResponseBuilder;

    public CollateralService(CollateralResponseBuilder collateralResponseBuilder,
                             CollateralMapper collateralMapper,
                             CollateralDao collateralDao,
                             UserMapper userMapper,
                             UserDao userDao) {
        this.userDao = userDao;
        this.userMapper = userMapper;
        this.collateralDao = collateralDao;
        this.collateralMapper = collateralMapper;
        this.collateralResponseBuilder = collateralResponseBuilder;
    }

    @Transactional
    public ResponseEntity<?> processResponse(String response, CollateralRequestDTO collateralRequestDTO) {
        log.debug("Processing successful response for collateralRequest: {}", collateralRequestDTO.getNationalId());

        List<CollateralDTO> collateralListDTO = collateralResponseBuilder.parse(response, Constants.COLLATERALREQUEST);

        if(collateralListDTO == null || collateralListDTO.isEmpty()) {
            log.error("Failed to parse collateral details from response.");
            return ResponseEntity.status(404).body("Collateral not found");
        }

        UserDTO userDTO = userDao.findByNationalId(collateralRequestDTO.getNationalId())
                .map(userMapper::toDto)
                .orElseThrow(() -> new BadRequestException("User not found."));

        log.info("Deleting existing collaterals for userId: {}", userDTO.getId());
        collateralDao.deleteByUserId(userDTO.getId());

        collateralListDTO = collateralListDTO.stream()
                .map(collateralDTO -> {
                    collateralDTO.setUser(userDTO);
                    collateralDTO.setId(null);
                    collateralDTO.setIsDefault(false);
                    log.info("Saving collateral with number {}", collateralDTO.getCollateralNumber());
                    return save(collateralDTO);
                })
                .collect(Collectors.toList());

        setDefaultCollateral(collateralListDTO);

        return ResponseEntity.ok(collateralListDTO);
    }

    public void setDefaultCollateral(List<CollateralDTO> collateralListDTO) {
        log.debug("Setting default collateral details...");

        Optional<CollateralDTO> logbookCollateral = collateralListDTO.stream()
                .filter(c -> c.getCollateralType() != null &&
                        "logbook".equalsIgnoreCase(c.getCollateralType()))
                .findFirst();

        if (logbookCollateral.isPresent()) {
            logbookCollateral.get().setIsDefault(true);
            update(logbookCollateral.get());

            log.info("Set logbook collateral {} as default", logbookCollateral.get().getCollateralNumber());
        } else if (!collateralListDTO.isEmpty()) {
            collateralListDTO.get(0).setIsDefault(true);
            update(collateralListDTO.get(0));

            log.info("No logbook found. Set collateral {} as default",
                    collateralListDTO.get(0).getCollateralNumber());
        }
    }

    public CollateralDTO save(CollateralDTO collateralDTO) {
        Collateral collateral = collateralMapper.toEntity(collateralDTO);
        collateral = collateralDao.save(collateral);
        return collateralMapper.toDto(collateral);
    }

    public CollateralDTO update(CollateralDTO collateralDTO) {
        if (collateralDTO.getId() == null) {
            throw new IllegalArgumentException("Collateral ID must not be null for update.");
        }
        Collateral collateral = collateralMapper.toEntity(collateralDTO);
        collateral = collateralDao.save(collateral);
        return collateralMapper.toDto(collateral);
    }

    public Page<CollateralDTO> findByCriteria(CollateralCriteria criteria, Pageable pageable) {
        return collateralDao.findAll(CollateralSpecification.byCriteria(criteria), pageable)
                .map(collateralMapper::toDto);
    }

    public Optional<CollateralDTO> findOne(Long id) {
        return collateralDao.findById(id).map(collateralMapper::toDto);
    }

    public void delete(Long id) {
        collateralDao.deleteById(id);
    }

    public List<CollateralDTO> getCollateralsByUserId(Long userId) {
        return collateralDao.findByUserId(userId).stream()
                .map(collateralMapper::toDtoWithoutUser)
                .collect(Collectors.toList());
    }
}
