package com.example.negocio_backend.Repositories;

import com.example.negocio_backend.Entities.Message;
import com.example.negocio_backend.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    @Query("SELECT m FROM Message m " +
            "WHERE (m.sender.id = :senderId AND m.receiver.id = :receiverId) " +
            "   OR (m.sender.id = :receiverId AND m.receiver.id = :senderId) " +
            "ORDER BY m.localDateTime ASC")
    List<Message> findMessagesBetween(@Param("senderId") Long senderId,
                                      @Param("receiverId") Long receiverId);

}
