package com.example.it210_session15_bai2c.service;

import com.example.it210_session15_bai2c.eenum.OrderStatus;
import com.example.it210_session15_bai2c.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public void cancelOrder(Long orderId) {
        if (orderId == null || orderId <= 0) {
            throw new IllegalArgumentException("orderId không hợp lệ");
        }
        int updated = orderRepository.cancelFraudulentOrder(
                orderId,
                OrderStatus.CANCELLED,
                OrderStatus.DELIVERED
        );

        // ✅ Kiểm tra kết quả
        if (updated == 0) {
            throw new RuntimeException(
                    "Không thể hủy đơn (không tồn tại hoặc đã giao)"
            );
        }
    }
}