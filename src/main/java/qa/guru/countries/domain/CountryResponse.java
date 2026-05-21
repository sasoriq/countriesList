package qa.guru.countries.domain;

import java.util.UUID;

public record CountryResponse(UUID id, String name, String code) {}
