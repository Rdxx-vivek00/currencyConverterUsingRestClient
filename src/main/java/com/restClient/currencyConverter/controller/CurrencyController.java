package com.restClient.currencyConverter.controller;

import com.restClient.currencyConverter.clients.CurrencyClient;
import com.restClient.currencyConverter.service.CurrencyService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/convertCurrency")
@RequiredArgsConstructor
@Tag(name = "Currency Converter", description = "Currency conversion APIs")
public class CurrencyController {

    private final CurrencyService currencyService;

    @GetMapping
    public ResponseEntity<Double> convertCurrency(@RequestParam String fromCurrency,
                                                    @RequestParam String toCurrency,
                                                  @RequestParam Double units
                                                  )
    {
          return ResponseEntity.ok(currencyService.convertCurrency(fromCurrency,toCurrency,units));
    }
}
