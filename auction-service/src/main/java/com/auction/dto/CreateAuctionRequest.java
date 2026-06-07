package com.auction.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateAuctionRequest {

    @NotBlank
    private String itemName;

    @NotNull
    private Long sellerId;

    @NotNull
    private BigDecimal startPrice;

    @NotNull
    private Integer durationHours;

}