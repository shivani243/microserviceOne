package com.example.microserviceOne.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private boolean needsJob;
    private boolean hasJob;
    public boolean isNeedsJob() { return needsJob; }
    public boolean isHasJob() { return hasJob; }
}

