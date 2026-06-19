package pl.pjatk.CurrencyService.Model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Schema(description = "Encja reprezentująca kurs waluty pobrany z NBP i zapisany w bazie danych")
public class Currency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unikalny identyfikator w bazie danych", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Trzyliterowy kod waluty", example = "USD")
    private String code;

    @Schema(description = "Średni kurs waluty z dnia pobrania", example = "4.05")
    private Double rate;

    public Currency() {}

    public Currency(String code, Double rate) {
        this.code = code;
        this.rate = rate;
    }

    // Gettery i settery...
    public Long getId() { return id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Double getRate() { return rate; }
    public void setRate(Double rate) { this.rate = rate; }
}