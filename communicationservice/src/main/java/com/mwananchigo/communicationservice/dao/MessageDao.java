package com.mwananchigo.communicationservice.dao;

import com.mwananchigo.communicationservice.model.Message;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface MessageDao extends JpaRepository<Message, Long>, JpaSpecificationExecutor<Message> {
    Optional<Message> findFirstByRequestIdAndStatus(String requestId, String status);

    List<Message> findByStatus(String status);

    List<Message> findTop500ByStatusAndRetryCountLessThan(String status, Integer retryCount);

    @Modifying
    @Query("update Message m "
            + "set m.read = true, "
            + "m.readAt = :readAt "
            + "where m.phoneNumber = :phoneNumber "
            + "and m.channel = :channel "
            + "and (m.read = false or m.read is null)")
    int markAllAsReadByPhoneNumber(@Param("phoneNumber") String phoneNumber, @Param("readAt") LocalDateTime readAt, String channel);
}
