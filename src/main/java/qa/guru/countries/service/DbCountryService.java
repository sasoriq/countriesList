package qa.guru.countries.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import qa.guru.countries.data.CountryRepository;
import qa.guru.countries.data.entity.CountryEntity;
import qa.guru.countries.domain.CountryResponse;
import qa.guru.countries.domain.CreateCountryRequest;
import qa.guru.countries.domain.UpdateCountryRequest;
import qa.guru.countries.mapper.CountryMapper;

import java.util.List;

@Service
public class DbCountryService implements CountryService {

    private final CountryRepository countryRepository;
    private final CountryMapper mapper;

    public DbCountryService(CountryRepository countryRepository, CountryMapper mapper) {
        this.countryRepository = countryRepository;
        this.mapper = mapper;
    }

    @Override
    public List<CountryResponse> allCountries() {
        return countryRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public CountryResponse updateCountry(String code, UpdateCountryRequest request) {
        CountryEntity countryEntity = countryRepository.findByCode(code)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Country not found"));
        countryEntity.setName(request.name());
        CountryEntity updatedCountry = countryRepository.save(countryEntity);
        return mapper.toResponse(updatedCountry);
    }

    @Override
    public CountryResponse addCountry(CreateCountryRequest createCountryRequest) {
        if (countryRepository.existsByCode(createCountryRequest.code())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Country already exists");
        }
        CountryEntity countryEntity = new CountryEntity();
        countryEntity.setName(createCountryRequest.name());
        countryEntity.setCode(createCountryRequest.code());
        countryRepository.save(countryEntity);
        return mapper.toResponse(countryEntity);
    }
}
