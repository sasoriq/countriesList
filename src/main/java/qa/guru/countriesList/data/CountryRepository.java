package qa.guru.countriesList.data;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.proxy.HibernateProxy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public interface CountryRepository extends JpaRepository<CountryRepository.CountryEntity, String> {

    Optional<CountryEntity> findByCode(String code);

    Boolean existsByCode(String code);

    @Setter
    @Getter
    @Entity
    @Table(name = "countries")
    class CountryEntity implements Serializable {
        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        @Column(name = "id", nullable = false, columnDefinition = "UUID default gen_random_uuid()")
        private UUID id;

        @Column(nullable = false)
        private String name;

        @Column(nullable = false)
        private String code;

        @Override
        public final boolean equals(Object o) {
            if (this == o) return true;
            if (o == null) return false;
            Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer()
                    .getPersistentClass() : o.getClass();
            Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer()
                    .getPersistentClass() : this.getClass();
            if (thisEffectiveClass != oEffectiveClass) return false;
            CountryEntity that = (CountryEntity) o;
            return id != null && Objects.equals(id, that.id);
        }

        @Override
        public final int hashCode() {
            return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer()
                    .getPersistentClass()
                    .hashCode() : getClass().hashCode();
        }
    }
}