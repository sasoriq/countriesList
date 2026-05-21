package qa.guru.countries.service;

import qa.guru.countries.domain.CountryResponse;
import qa.guru.countries.domain.CreateCountryRequest;
import qa.guru.countries.domain.UpdateCountryRequest;

import java.util.List;
import java.util.Optional;

public interface CountryService {

    List<CountryResponse> allCountries();

    CountryResponse updateCountry(String code, UpdateCountryRequest request);

    CountryResponse addCountry(CreateCountryRequest request);
}