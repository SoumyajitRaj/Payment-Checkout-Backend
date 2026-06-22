package com.soumyait.payment.service;

import java.util.UUID;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;

@Service
public class RazorpayService {
	@Value("${razorpay.key.id}")
	private String keyId;
	@Value("${razorpay.key.secret}")
	private String keySecret;
	public com.razorpay.Order createRazorpayOrder(int amountInPaise, String currency) throws RazorpayException{
		RazorpayClient client=new  RazorpayClient(keyId,keySecret);
		JSONObject orderRequest=new JSONObject();
		orderRequest.put("amount",amountInPaise);
		orderRequest.put("currency", currency);
		orderRequest.put("receipt","rcpt-"+UUID.randomUUID().toString().substring(0, 30));
		orderRequest.put("payment_capture", 1);
		return client.orders.create(orderRequest);
	}
	public boolean verifySignature(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature) {
        try {
            JSONObject options = new JSONObject();
            options.put("razorpay_order_id", razorpayOrderId);
            options.put("razorpay_payment_id", razorpayPaymentId);
            options.put("razorpay_signature", razorpaySignature);
            return Utils.verifyPaymentSignature(options, keySecret);
        } catch (RazorpayException e) {
            return false;
        }
    }

    public String getKeyId() {
        return keyId;
    }

}
