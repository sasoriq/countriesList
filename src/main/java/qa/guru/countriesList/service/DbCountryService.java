package qa.guru.countriesList.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import qa.guru.countriesList.data.CountryRepository;
import qa.guru.countriesList.domain.Country;

import java.util.List;
import java.util.Optional;

@Component
public class DbCountryService implements CountryService {

    private final CountryRepository countryRepository;

    @Autowired
    public DbCountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    public List<Country> allCountries() {
        return countryRepository.findAll()
                .stream()
                .map(countryEntity -> new Country(countryEntity.getName(), countryEntity.getCode()))
                .toList();
    }

    @Override
    public Optional<Country> updateCountry(String country, String code) {
        CountryRepository.CountryEntity countryEntity = countryRepository.findByCode(code)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Country not found"));
        countryEntity.setName(country);
        CountryRepository.CountryEntity updatedCountry = countryRepository.save(countryEntity);
        return Optional.of(new Country(updatedCountry.getName(), updatedCountry.getCode()));
    }

    @Override
    public Country addCountry(Country country) {
        if (countryRepository.existsByCode(country.code())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Country already exists");
        }
        CountryRepository.CountryEntity countryEntity = new CountryRepository.CountryEntity();
        countryEntity.setName(country.name());
        countryEntity.setCode(country.code());
        countryRepository.save(countryEntity);
        return new Country(countryEntity.getName(), countryEntity.getCode());
    }
}
