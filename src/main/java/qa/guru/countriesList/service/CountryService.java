package qa.guru.countriesList.service;

import qa.guru.countriesList.domain.Country;

import java.util.List;
import java.util.Optional;

public interface CountryService {

    List<Country> allCountries();

    Optional<Country> updateCountry(String country, String code);

    Country addCountry(Country country);
}