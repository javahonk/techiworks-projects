package com.example.rates;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import java.math.BigDecimal;

@WebService(targetNamespace = "http://example.com/rates")
public interface RateService {

    @WebMethod
    @WebResult(name = "rate")
    BigDecimal getRate(@WebParam(name = "currency") String currency)
            throws UnknownCurrencyException;
}
