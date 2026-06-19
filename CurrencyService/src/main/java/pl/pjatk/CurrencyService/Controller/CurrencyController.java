package pl.pjatk.CurrencyService.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.pjatk.CurrencyService.service.CurrencyService;

@RestController
@RequestMapping("/currencies")
@Tag(name = "Currency API", description = "Endpointy do zarządzania kursami walut i komunikacji z API NBP")
public class CurrencyController {

    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping("/{code}")
    @Operation(summary = "Pobierz kurs waluty", description = "Łączy się z API NBP, pobiera aktualny średni kurs dla podanego kodu waluty (np. USD, EUR) i zapisuje go w bazie danych MySQL.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pomyślnie pobrano i zapisano kurs waluty"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono waluty o podanym kodzie w systemie NBP", content = @Content),
            @ApiResponse(responseCode = "500", description = "Błąd połączenia z zewnętrznym API NBP", content = @Content)
    })
    public ResponseEntity<Double> getCurrencyRate(@PathVariable String code) {
        return ResponseEntity.ok(currencyService.getAndSaveRate(code));
    }
}