package guru.qa.country_service.service;

import guru.qa.country_service.domain.Country;

import java.util.List;


public interface CountryService {

    List<Country> allCountries();

    Country createCountry(Country country);

    Country updateCountry(Country country);

}
