package com.Zerodha.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "holding")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Holding {
    private String id;
    private String name;
    private int qty;
    private int avg;
    private int price;
    private String net;
    private String day;
}
