package com.restClient.currencyConverter.service;

import com.restClient.currencyConverter.clients.CurrencyClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CurrencyService {

    private final CurrencyClient currencyClient;

    public Double convertCurrency(String from, String to, Double units)
    {
        Double rate=currencyClient.getConversionRate(from,to);
        Double convertedAmount=units*rate;

        return convertedAmount;
    }
}
