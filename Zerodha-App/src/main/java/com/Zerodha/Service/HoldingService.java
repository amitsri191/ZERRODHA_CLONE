package com.Zerodha.Service;

import com.Zerodha.Entity.Holding;
import com.Zerodha.Repository.HoldingRepo;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class HoldingService {
    private final HoldingRepo holdingRepo;
    public @Nullable List<Holding> getHolding() {
        return holdingRepo.findAll();
    }

    public @Nullable Holding postHolding(Holding holding) {
        return holdingRepo.save(holding);
    }
}
