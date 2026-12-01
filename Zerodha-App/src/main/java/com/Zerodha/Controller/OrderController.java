package com.Zerodha.Controller;

import com.Zerodha.Entity.Order;
import com.Zerodha.Service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping("/order")
@Slf4j
public class OrderController {
    private final OrderService orderService;
    @GetMapping("/get")
    public ResponseEntity<List<Order>> getOrder(){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getOrder());
    }

    @PostMapping("/post")
    public ResponseEntity<Order> Postorder(@RequestBody Order order){
        log.info("data is going to service class{}", order);
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.postOrder(order));
    }
}
