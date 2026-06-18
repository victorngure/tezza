package com.tezza.userservice.service;

import com.tezza.userservice.criteria.AccessRuleCriteria;
import com.tezza.userservice.dao.AccessRuleDao;
import com.tezza.userservice.dto.AccessRuleDTO;
import com.tezza.userservice.dto.RoleDTO;
import com.tezza.userservice.dto.RoleModulePermissionDTO;
import com.tezza.userservice.mapper.AccessRuleMapper;
import com.tezza.userservice.model.AccessRule;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.specification.AccessRuleSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class AccessRuleService {
    private static final Logger log = LoggerFactory.getLogger(AccessRuleService.class);

    private final RoleService roleService;
    private final AccessRuleDao accessRuleDao;
    private final AccessRuleMapper accessRuleMapper;

    public AccessRuleService(
            RoleService roleService,
            AccessRuleDao accessRuleDao,
            AccessRuleMapper accessRuleMapper) {
        this.roleService = roleService;
        this.accessRuleDao = accessRuleDao;
        this.accessRuleMapper = accessRuleMapper;
    }

    public AccessRuleDTO save(AccessRuleDTO accessRuleDTO) {
        if(accessRuleDTO.getRole() ==null || accessRuleDTO.getRole().getId()==null){
            log.error("Role id is null");
            throw new BadRequestException("Role is required to create access rule");
        }

        if(accessRuleDTO.getModule() ==null || accessRuleDTO.getModule().isEmpty()){
            log.error("Module is null or empty");
            throw new BadRequestException("Module is required to create access rule");
        }

        if(accessRuleDTO.getActions() ==null || accessRuleDTO.getActions().isEmpty()){
            log.error("Actions are null or empty");
            throw new BadRequestException("At least one action is required to create access rule");
        }

        if(accessRuleDao.existsByRoleIdAndModule(accessRuleDTO.getRole().getId(), accessRuleDTO.getModule())) {
            log.error("Access rule already exists for role id: {} and module: {}", accessRuleDTO.getRole().getId(), accessRuleDTO.getModule());
            throw new BadRequestException("Access rule already exists for the specified role and module");
        }

        AccessRule accessRule = accessRuleMapper.toEntity(accessRuleDTO);
        accessRule = accessRuleDao.save(accessRule);
        return accessRuleMapper.toDto(accessRule);
    }

    public AccessRuleDTO update(AccessRuleDTO accessRuleDTO) {
        AccessRule accessRule = accessRuleMapper.toEntity(accessRuleDTO);
        accessRule = accessRuleDao.save(accessRule);
        return accessRuleMapper.toDto(accessRule);
    }

    @Transactional(readOnly = true)
    public Page<AccessRuleDTO> findByCriteria(AccessRuleCriteria criteria, Pageable pageable) {
        Specification<AccessRule> specification = AccessRuleSpecification.byCriteria(criteria);
        return accessRuleDao.findAll(specification, pageable)
                .map(accessRuleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public long countByCriteria(AccessRuleCriteria criteria) {
        Specification<AccessRule> specification = AccessRuleSpecification.byCriteria(criteria);
        return accessRuleDao.count(specification);
    }

    @Transactional(readOnly = true)
    public AccessRuleDTO findOne(Long id) {
        return accessRuleDao.findById(id)
                .map(accessRuleMapper::toDto)
                .orElse(new AccessRuleDTO());
    }

    public void delete(Long id) {
        accessRuleDao.deleteById(id);
    }

    public RoleModulePermissionDTO loadRolePermissions(Long roleId) {
        log.info("Finding permissions by role ID: {}", roleId);

        RoleModulePermissionDTO roleModulePermissionDTO = new RoleModulePermissionDTO();
        List<RoleModulePermissionDTO.PermissionsLiteDTO> permissionsLiteDTOS = new ArrayList<>();

        RoleDTO role = roleService.findOne(roleId);
        if(role.getId() == null) {
            log.warn("Role not found for ID: {}", roleId);
            return new RoleModulePermissionDTO();
        }

        roleModulePermissionDTO.setRole(role.getName());

        List<AccessRule> accessRules = accessRuleDao.findAllByRoleId(roleId);

        for (AccessRule accessRule : accessRules) {
            permissionsLiteDTOS.add(
                    new RoleModulePermissionDTO.PermissionsLiteDTO(
                            accessRule.getModule(),
                            accessRule.getActions(),
                            accessRule.getScope()
                    )
            );
        }

        roleModulePermissionDTO.setPermissions(permissionsLiteDTOS);

        return roleModulePermissionDTO;
    }
}

