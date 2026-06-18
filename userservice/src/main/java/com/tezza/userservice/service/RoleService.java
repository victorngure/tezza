package com.tezza.userservice.service;

import com.tezza.userservice.criteria.RoleCriteria;
import com.tezza.userservice.dao.RoleDao;
import com.tezza.userservice.dto.RoleDTO;
import com.tezza.userservice.mapper.RoleMapper;
import com.tezza.userservice.model.Role;
import com.tezza.userservice.specification.RoleSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RoleService {
    private static final Logger log = LoggerFactory.getLogger(RoleService.class);

    private final RoleDao roleDao;
    private final RoleMapper roleMapper;

    public RoleService(RoleDao roleDao, RoleMapper roleMapper) {
        this.roleDao = roleDao;
        this.roleMapper = roleMapper;
    }

    public RoleDTO save(RoleDTO roleDTO) {
        Role role = roleMapper.toEntity(roleDTO);
        role = roleDao.save(role);
        return roleMapper.toDto(role);
    }

    public RoleDTO update(RoleDTO roleDTO) {
        Role role = roleMapper.toEntity(roleDTO);
        role = roleDao.save(role);
        return roleMapper.toDto(role);
    }

    @Transactional(readOnly = true)
    public Page<RoleDTO> findByCriteria(RoleCriteria criteria, Pageable pageable) {
        Specification<Role> specification = RoleSpecification.byCriteria(criteria);
        return roleDao.findAll(specification, pageable)
                .map(roleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public long countByCriteria(RoleCriteria criteria) {
        Specification<Role> specification = RoleSpecification.byCriteria(criteria);
        return roleDao.count(specification);
    }

    @Transactional(readOnly = true)
    public RoleDTO findOne(Long id) {
        return roleDao.findById(id)
                .map(roleMapper::toDto)
                .orElse(new RoleDTO());
    }

    public void delete(Long id) {
        roleDao.deleteById(id);
    }

    public RoleDTO findByName(String name) {
        return roleDao.findByName(name)
                .map(roleMapper::toDto)
                .orElse(new RoleDTO());
    }

    public boolean existsById(Long id) {
        return roleDao.existsById(id);
    }
}
