package qa.guru.countriesList.controlller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import qa.guru.countriesList.domain.Country;
import qa.guru.countriesList.service.CountryService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/countries")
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

    @PatchMapping("/{code}")
    public Optional<Country> update(@PathVariable String code, @RequestBody Country country) {
        return countryService.updateCountry(country.name(), code);
    }

    @PostMapping
    public Country add(@RequestBody Country country) {
        return countryService.addCountry(country);
    }
}
