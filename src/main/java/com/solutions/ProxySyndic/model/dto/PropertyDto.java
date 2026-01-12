package com.solutions.ProxySyndic.model.dto;

import com.solutions.ProxySyndic.model.dto.PropertyDto;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.solutions.ProxySyndic.domain.Property;
import jakarta.validation.constraints.NotNull;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiModel;
import lombok.NoArgsConstructor;
import lombok.Data;

import javax.persistence.Column;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@NoArgsConstructor
@ApiModel(value = "PropertyDto", description = "The propertyDetail payload")
public class PropertyDto implements Comparable<PropertyDto> {

    @NotNull(message = "id is required")
    @ApiModelProperty(value = "id", required = true)
    private Long id;

    @ApiModelProperty(value = "ownerId", required = false)
    private Long ownerId;

    @NotNull(message = "unitNUmber is required")
    @ApiModelProperty(value = "unit_number", required = true)
    private String unitNumber;

    @ApiModelProperty(value = "name", required = false)
    private String name;

    @ApiModelProperty(value = "Property_type", required = false)
    private String propertyType;

    @NotNull(message = "size is required")
    @ApiModelProperty(value = "size", required = true)
    private String size;

    @Column(name = "imageUrl")
    private String imageUrl;

    @ApiModelProperty(value = "imageUrl", required = false)
    private LocalDateTime created_at;

    public PropertyDto(Property property) {
        this.unitNumber = property.getUnitNumber();
        this.name = property.getName();
        this.propertyType = property.getType();
        this.size = property.getSize();
        this.imageUrl = property.getImageUrl();
        this.created_at = property.getCreated_at();
    }

    @Override
    public int compareTo(PropertyDto e) {
        return e.getId().compareTo(this.id);
    }
}
