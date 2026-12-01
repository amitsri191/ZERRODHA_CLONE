package com.Zerodha.Repository;

import com.Zerodha.Entity.Holding;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HoldingRepo extends MongoRepository<Holding,String> {
}
