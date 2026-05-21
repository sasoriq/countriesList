package qa.guru.countries.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import qa.guru.countries.domain.CountryResponse;
import qa.guru.countries.domain.CreateCountryRequest;
import qa.guru.countries.domain.UpdateCountryRequest;
import qa.guru.countries.service.CountryService;

import java.util.List;

@RestController
@RequestMapping("api/countries")
public class CountryController {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/all")
    public List<CountryResponse> all() {
        return countryService.allCountries();
    }

    @PatchMapping("/{code}")
    public CountryResponse update(@PathVariable String code, @RequestBody UpdateCountryRequest request) {
        return countryService.updateCountry(code, request);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CountryResponse add(@RequestBody CreateCountryRequest request) {
        return countryService.addCountry(request);
    }
}
