package com.Zerodha.Repository;

import com.Zerodha.Entity.Position;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PositionRepo extends MongoRepository<Position,String> {
}
