package guru.qa.country_service.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import guru.qa.country_service.data.CountryEntity;
import guru.qa.country_service.data.CountryRepository;
import guru.qa.country_service.domain.Country;
import jakarta.annotation.Nonnull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class DbCountryService implements CountryService {

    private final CountryRepository countryRepository;

    @Autowired
    public DbCountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    public List<Country> allCountries() {
        ObjectMapper objectMapper = new ObjectMapper();

        try (InputStream is = getClass().getResourceAsStream("/content/countries.json")) {
            JsonNode root = objectMapper.readTree(is);

            List<Country> result = new ArrayList<>();

            for (JsonNode country : root) {
                String name = country.path("name").asText();
                String symbol = country.path("symbol").asText();
                result.add(new Country(UUID.randomUUID(), name, symbol));
            }

            return result;
        } catch (IOException e) {
            throw new RuntimeException("Failed to load countries", e);
        }
    }

    @Override
    @Transactional
    public @Nonnull Country createCountry(Country country) {
        return Country.fromEntity(this.save(country));
    }

    @Override
    @Transactional
    public @Nonnull
    Country updateCountry(Country country) {
        CountryEntity countryEntity = countryRepository.findByName(country.name())
                .orElseThrow(() -> new NullPointerException("Can`t find country by id: '" + country.id() + "'"));

        final String countryName = country.name();
        final String countrySymbol = country.symbol();

        countryEntity.setName(countryName);
        countryEntity.setSymbol(countrySymbol);

        return Country.fromEntity(countryRepository.save(countryEntity));
    }

    @Nonnull
    @Transactional
    CountryEntity save(Country country) {
        final String name = country.name();
        final String symbol = country.symbol();

        CountryEntity ce = new CountryEntity();
        ce.setName(name);
        ce.setSymbol(symbol);
        return countryRepository.save(ce);
    }

}
