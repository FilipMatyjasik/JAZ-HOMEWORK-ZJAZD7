package pl.pjatk.CurrencyService.dto;

import java.util.List;

public class NbpResponse {
    private String code;
    private List<RateDto> rates;

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public List<RateDto> getRates() { return rates; }
    public void setRates(List<RateDto> rates) { this.rates = rates; }

    public static class RateDto {
        private Double mid;
        public Double getMid() { return mid; }
        public void setMid(Double mid) { this.mid = mid; }
    }
}