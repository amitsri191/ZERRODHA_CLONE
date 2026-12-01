package com.Zerodha.Repository;

import com.Zerodha.Entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepo extends MongoRepository<Order,String> {
}
