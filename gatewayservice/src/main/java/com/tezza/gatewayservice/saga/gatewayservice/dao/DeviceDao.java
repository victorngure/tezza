package com.tezza.gatewayservice.saga.gatewayservice.dao;

import com.tezza.gatewayservice.saga.gatewayservice.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceDao extends JpaRepository<Device, Long>, JpaSpecificationExecutor<Device> {

    Optional<Device> findByDeviceId(String deviceId);
    Optional<Device> findByClientId(String clientId);
    Optional<Device> findTopByDeviceOwnerOrderByModifiedAtDesc(String deviceOwner);
    List<Device> findAllByDeviceOwnerOrderByModifiedAtDesc(String deviceOwner);

    boolean existsByDeviceId(String deviceId);

    boolean existsByClientId(String clientId);
}
