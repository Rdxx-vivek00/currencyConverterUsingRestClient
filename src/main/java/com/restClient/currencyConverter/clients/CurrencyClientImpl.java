package com.restClient.currencyConverter.clients;

import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriBuilder;

import java.lang.reflect.Type;
import java.util.Map;


@Service
@RequiredArgsConstructor
@Slf4j
public class CurrencyClientImpl implements CurrencyClient{

    private final RestClient restClient;

    @Value("${currency.api.key}")
    private String API_KEY;

    @Override
    public Double getConversionRate(String fromCurrency, String toCurrency) {

        log.trace("tring to fetch conversion rate from {} to {}",fromCurrency,toCurrency);
        try{
            Map<String,Map<String,Double>> response=restClient.get()
                    .uri(UriBuilder->UriBuilder
                            .path("/v1/latest")
                            .queryParam("apikey",API_KEY)
                            .queryParam("base currency",fromCurrency)
                            .queryParam("currencies",toCurrency)
                            .build())
                    .retrieve()
                    .body(new ParameterizedTypeReference<>(){}
                    );
            Double rate=response.get("Data").get(toCurrency);
            log.info("Successfully retrieved conversion rate");
            log.trace("Conversion rate {} -> {} : {}", fromCurrency, toCurrency, rate);
            return rate;
        }catch (Exception e) {

            log.error("Exception occurred while fetching conversion rate", e);
            throw new RuntimeException("Currency API call failed", e);
        }
    }
}
