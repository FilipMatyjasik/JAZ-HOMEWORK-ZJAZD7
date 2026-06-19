package pl.pjatk.ExchangeService.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ExchangeService {

    private final RestTemplate restTemplate;

    public ExchangeService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Double getExchangeRate(String code) {
        String currencyServiceUrl = "http://localhost:8080/currencies/" + code;

        try {
            return restTemplate.getForObject(currencyServiceUrl, Double.class);
        } catch (HttpStatusCodeException e) {
            // PRACA DOMOWA: Zamiana błędu 500 na 502
            if (e.getStatusCode() == HttpStatus.INTERNAL_SERVER_ERROR) {
                throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Błąd wewnętrzny serwisu walut (502)");
            }
            // Zwróć oryginalny błąd (np. 404), jeśli to nie 500
            throw new ResponseStatusException(e.getStatusCode(), e.getMessage());
        } catch (ResourceAccessException e) {
            // PRACA DOMOWA: Brak połączenia z serwisem 8080 (Gateway Timeout)
            throw new ResponseStatusException(HttpStatus.GATEWAY_TIMEOUT, "Brak połączenia z serwisem walut (504)");
        }
    }
}