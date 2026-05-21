package qa.guru.countries.mapper;

import org.springframework.stereotype.Component;
import qa.guru.countries.data.entity.CountryEntity;
import qa.guru.countries.domain.CountryResponse;

@Component
public class CountryMapper {
    public CountryResponse toResponse(CountryEntity entity) {
        return new CountryResponse(
            entity.getId(),
            entity.getName(),
            entity.getCode()
        );
    }
}
