package guru.qa.country_service.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import guru.qa.country_service.data.CountryEntity;
import jakarta.annotation.Nonnull;

import java.util.UUID;

public record Country(
        @JsonProperty("id")
        UUID id,
        @JsonProperty
        String name,
        @JsonProperty
        String symbol)
{
    public static @Nonnull Country fromEntity(@Nonnull CountryEntity entity) {
        return new Country(
                entity.getId(),
                entity.getName(),
                entity.getSymbol()
        );
    }
}
