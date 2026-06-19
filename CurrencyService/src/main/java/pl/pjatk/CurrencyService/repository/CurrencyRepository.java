package pl.pjatk.CurrencyService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.pjatk.CurrencyService.Model.Currency;

public interface CurrencyRepository extends JpaRepository<Currency, Long> {
}