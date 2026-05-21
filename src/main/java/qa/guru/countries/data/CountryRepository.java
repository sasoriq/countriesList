package qa.guru.countries.data;

import org.springframework.data.jpa.repository.JpaRepository;
import qa.guru.countries.data.entity.CountryEntity;

import java.util.Optional;
import java.util.UUID;

public interface CountryRepository extends JpaRepository<CountryEntity, UUID> {

    Optional<CountryEntity> findByCode(String code);

    Boolean existsByCode(String code);
}