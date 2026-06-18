package com.tezza.gatewayservice.saga.gatewayservice.specification;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.DeviceCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.model.Device;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;

import static com.tezza.gatewayservice.shared.generic.GenericSpecification.addGenericFilters;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addInstantDateFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addIntegerFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addLongFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addStringFilter;

public final class DeviceSpecification {

    private DeviceSpecification() {
        //
    }

    public static Specification<Device> createSpecification(DeviceCriteria criteria) {
        return (root, query, builder) -> {
            if (criteria == null) {
                return builder.conjunction();
            }

            if (criteria.getDistinct() != null && query != null) {
                query.distinct(criteria.getDistinct());
            }

            var predicates = new ArrayList<Predicate>();

            addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getFirstSeen() != null) {
                addInstantDateFilter(predicates, builder, root.get("firstSeen"), criteria.getFirstSeen());
            }
            if (criteria.getLastSeen() != null) {
                addInstantDateFilter(predicates, builder, root.get("lastSeen"), criteria.getLastSeen());
            }
            if (criteria.getLastIpAddress() != null) {
                addStringFilter(predicates, builder, root.get("lastIpAddress"), criteria.getLastIpAddress());
            }
            if (criteria.getFcmToken() != null) {
                addStringFilter(predicates, builder, root.get("fcmToken"), criteria.getFcmToken());
            }
            if (criteria.getDeviceId() != null) {
                addStringFilter(predicates, builder, root.get("deviceId"), criteria.getDeviceId());
            }
            if (criteria.getOperatingSystem() != null) {
                addStringFilter(predicates, builder, root.get("operatingSystem"), criteria.getOperatingSystem());
            }
            if (criteria.getPlatform() != null) {
                addStringFilter(predicates, builder, root.get("platform"), criteria.getPlatform());
            }
            if (criteria.getAppVersion() != null) {
                addStringFilter(predicates, builder, root.get("appVersion"), criteria.getAppVersion());
            }
            if (criteria.getBuildNumber() != null) {
                addIntegerFilter(predicates, builder, root.get("buildNumber"), criteria.getBuildNumber());
            }
            if (criteria.getClientId() != null) {
                addStringFilter(predicates, builder, root.get("clientId"), criteria.getClientId());
            }
            if (criteria.getClientTokenHash() != null) {
                addStringFilter(predicates, builder, root.get("clientTokenHash"), criteria.getClientTokenHash());
            }
            if (criteria.getClientTokenIssuedAt() != null) {
                addInstantDateFilter(predicates, builder, root.get("clientTokenIssuedAt"), criteria.getClientTokenIssuedAt());
            }
            if (criteria.getDeviceOwner() != null) {
                addStringFilter(predicates, builder, root.get("deviceOwner"), criteria.getDeviceOwner());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
