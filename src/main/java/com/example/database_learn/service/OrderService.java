package com.example.database_learn.service;

import com.example.database_learn.dto.OrderDTO;
import com.example.database_learn.dto.OrderItemDTO;
import com.example.database_learn.entity.Order;
import com.example.database_learn.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    @Cacheable(
            value = "orders",
            key = "#userId + '-' + #status + '-' + #cursor + '-' + #size"
    )
    public List<OrderDTO> getOrders(
            Long userId,
            String status,
            LocalDateTime cursor,
            int size
    ) {

        Pageable pageable = PageRequest.of(0, size);

        List<Order> orders;

        if (cursor == null) {
            orders = orderRepository.findFirstPage(userId, status, pageable);
        } else {
            orders = orderRepository.findWithCursor(userId, status, cursor, pageable);
        }

        return orders.stream().map(order -> {
            List<OrderItemDTO> items = order.getItems().stream()
                    .map(i -> new OrderItemDTO(i.getId(), i.getQuantity(), i.getPrice()))
                    .toList();

            return new OrderDTO(
                    order.getId(),
                    order.getStatus(),
                    order.getTotalAmount(),
                    order.getCreatedAt(),
                    items
            );
        }).toList();
    }
}