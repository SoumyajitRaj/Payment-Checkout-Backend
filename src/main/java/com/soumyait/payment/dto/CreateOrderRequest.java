package com.soumyait.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor 
@AllArgsConstructor
public class CreateOrderRequest {
	private int amount;//in paise
	private String currency;

}
