package com.example.demo.repository;

import com.example.demo.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByUser_Id(Long userId);
    Optional<Ticket> findBySerialNumber(String serialNumber);
    List<Ticket> findByEvent_Id(Long eventId);
    void deleteByEvent_Id(Long eventId);
}
