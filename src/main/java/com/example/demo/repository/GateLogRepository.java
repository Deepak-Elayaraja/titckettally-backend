package com.example.demo.repository;

import com.example.demo.entity.GateLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GateLogRepository extends JpaRepository<GateLog, Long> {
    List<GateLog> findByTicket_Id(Long ticketId);
    void deleteByTicket_Id(Long ticketId);
}
