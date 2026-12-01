package com.Zerodha.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Position {
    private String id;
    private String product;
    private String name;
    private int qty;
    private int avg;
    private int price;
    private String net;
    private String day;
    private boolean isLoss;
}
