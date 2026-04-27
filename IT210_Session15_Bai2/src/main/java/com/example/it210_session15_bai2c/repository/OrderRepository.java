package com.example.it210_session15_bai2c.repository;

import com.example.it210_session15_bai2c.eenum.OrderStatus;
import com.example.it210_session15_bai2c.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Modifying
    @Transactional
    @Query("""
        UPDATE Order o
        SET o.status = :cancelStatus
        WHERE o.id = :orderId
          AND o.status <> :deliveredStatus
    """)
    int cancelFraudulentOrder(
            @Param("orderId") Long orderId,
            @Param("cancelStatus") OrderStatus cancelStatus,
            @Param("deliveredStatus") OrderStatus deliveredStatus
    );
}