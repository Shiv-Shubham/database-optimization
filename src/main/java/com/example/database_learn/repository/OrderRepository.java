package com.example.database_learn.repository;

import com.example.database_learn.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("""
    SELECT DISTINCT o FROM Order o
    JOIN FETCH o.items
    WHERE o.user.id = :userId
    AND o.status = :status
    AND o.createdAt < :cursor
    ORDER BY o.createdAt DESC
""")
    List<Order> findWithCursor(
            Long userId,
            String status,
            LocalDateTime cursor,
            Pageable pageable
    );
    @Query("""
    SELECT DISTINCT o FROM Order o
    JOIN FETCH o.items
    WHERE o.user.id = :userId
    AND o.status = :status
    ORDER BY o.createdAt DESC
""")
    List<Order> findFirstPage(
            Long userId,
            String status,
            Pageable pageable
    );
}
