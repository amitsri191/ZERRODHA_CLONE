package com.Zerodha.Service;

import com.Zerodha.Entity.Order;
import com.Zerodha.Repository.OrdersRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    private final OrdersRepo ordersRepo;
    public @Nullable List<Order> getOrder() {
        return ordersRepo.findAll();
    }

    public @Nullable Order postOrder(Order order) {
        log.info("data is going to saved{}",order);
        return ordersRepo.save(order);
    }
}
