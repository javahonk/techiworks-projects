package com.example.rates;

import jakarta.jws.WebService;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
@WebService(endpointInterface = "com.example.rates.RateService",
        targetNamespace = "http://example.com/rates",
        serviceName = "RateService", portName = "RatePort")
public class RateServiceImpl implements RateService {

    private final Map<String, BigDecimal> rates =
            Map.of("USD", new BigDecimal("1.08"), "GBP", new BigDecimal("0.86"));

    @Override
    public BigDecimal getRate(String currency) throws UnknownCurrencyException {
        BigDecimal rate = currency == null ? null : rates.get(currency);
        if (rate == null) {
            throw new UnknownCurrencyException("No rate for this currency");
        }
        return rate;
    }
}
