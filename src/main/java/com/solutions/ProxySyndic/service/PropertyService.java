package com.solutions.ProxySyndic.service;

import com.solutions.ProxySyndic.model.response.ProxySyndicResponse;
import com.solutions.ProxySyndic.model.dto.PropertyDto;
import com.solutions.ProxySyndic.domain.Property;
import jakarta.validation.constraints.NotNull;
import java.util.Collection;
import java.util.Optional;

public interface PropertyService {

    ProxySyndicResponse createProperty(@NotNull PropertyDto Property);

    Optional<Property> getPropertyByUnitNumber(@NotNull String unitNumber);

    Collection<Property> getAllProperties(int limit);

    ProxySyndicResponse editProperty(@NotNull String unitNumber, @NotNull PropertyDto propertyDto);

    String setPropertyIcon(@NotNull String unitNumber, String imageUrl);

    Boolean deletePropertyByEmail(@NotNull String unitNumber, Long id);
}
