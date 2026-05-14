package qa.guru.countriesList.data;

import org.springframework.data.jpa.repository.JpaRepository;
import qa.guru.countriesList.data.entity.CountryEntity;

import java.util.Optional;

public interface CountryRepository extends JpaRepository<CountryEntity, String> {

    Optional<CountryEntity> findByCode(String code);

    Boolean existsByCode(String code);
}