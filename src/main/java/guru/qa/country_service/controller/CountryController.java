package guru.qa.country_service.controller;

import guru.qa.country_service.domain.Country;
import guru.qa.country_service.service.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/country")
public class CountryController {

    private final CountryService countryService;

    @Autowired
    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/all")
    public List<Country> all() {
        return countryService.allCountries();
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Country createCountry(@RequestBody Country country) {
        return countryService.createCountry(country);
    }

    @PatchMapping("/update")
    @ResponseStatus(HttpStatus.OK)
    public Country updateCountry(@RequestBody Country country) {
        return countryService.updateCountry(country);
    }

}