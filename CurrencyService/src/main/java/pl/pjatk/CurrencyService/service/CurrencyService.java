package pl.pjatk.CurrencyService.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import pl.pjatk.CurrencyService.dto.NbpResponse;
import pl.pjatk.CurrencyService.Model.Currency;
import pl.pjatk.CurrencyService.repository.CurrencyRepository;

@Service
public class CurrencyService {

    private final CurrencyRepository currencyRepository;
    private final RestTemplate restTemplate;

    public CurrencyService(CurrencyRepository currencyRepository) {
        this.currencyRepository = currencyRepository;
        this.restTemplate = new RestTemplate();
    }

    public Double getAndSaveRate(String currencyCode) {
        String url = "http://api.nbp.pl/api/exchangerates/rates/a/" + currencyCode + "/?format=json";

        // Pobieramy dane z API NBP
        NbpResponse response = restTemplate.getForObject(url, NbpResponse.class);

        if (response != null && response.getRates() != null && !response.getRates().isEmpty()) {
            Double rate = response.getRates().get(0).getMid();

            // Zapisujemy do naszej bazy MySQL
            Currency currency = new Currency(currencyCode.toUpperCase(), rate);
            currencyRepository.save(currency);

            return rate;
        }
        throw new RuntimeException("Nie udało się pobrać kursu waluty z NBP");
    }
}