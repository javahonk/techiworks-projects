package com.example.client;

import com.example.rates.client.RateService;
import com.example.rates.client.RateService_Service;
import com.example.rates.client.UnknownCurrencyException;
import jakarta.xml.ws.BindingProvider;
import java.util.Map;

public class RateClient {

    public static void main(String[] args) {
        String address = System.getenv()
                .getOrDefault("RATES_URL", "http://localhost:8080/services/rates");
        RateService port = new RateService_Service().getRatePort();

        Map<String, Object> settings = ((BindingProvider) port).getRequestContext();
        settings.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, address);
        settings.put("com.sun.xml.ws.connect.timeout", 5_000);
        settings.put("com.sun.xml.ws.request.timeout", 10_000);

        try {
            System.out.println("USD: " + port.getRate("USD"));
            System.out.println("XYZ: " + port.getRate("XYZ"));
        } catch (UnknownCurrencyException e) {
            System.out.println("Service says: " + e.getMessage());
        }
    }
}
