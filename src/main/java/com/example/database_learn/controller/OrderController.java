package com.example.database_learn.controller;

import com.example.database_learn.dto.OrderDTO;
import com.example.database_learn.entity.Order;
import com.example.database_learn.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/cursor")
    public List<OrderDTO> getOrders(
            @RequestParam Long userId,
            @RequestParam String status,
            @RequestParam(required = false) String cursor,
            @RequestParam int size
    ) {

        LocalDateTime cursorTime = (cursor == null)
                ? null
                : LocalDateTime.parse(cursor);

        return orderService.getOrders(
                userId,
                status,
                cursorTime,
                size
        );
    }
}
