package com.Zerodha.Controller;

import com.Zerodha.Entity.Holding;
import com.Zerodha.Service.HoldingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/holding")
@RequiredArgsConstructor
public class HoldingController {
    private final HoldingService holdingService;

    @GetMapping("/get")
    public ResponseEntity<List<Holding>> getHolding(){
        return ResponseEntity.status(HttpStatus.OK).body(holdingService.getHolding());
    }

    @PostMapping("/post")
    public ResponseEntity<Holding> Postorder(@RequestBody Holding holding){
        return ResponseEntity.status(HttpStatus.CREATED).body(holdingService.postHolding(holding));
    }
}
