package com.restClient.currencyConverter.clients;

public interface CurrencyClient {
    Double getConversionRate(String fromCurrency,String toCurrency);

}
