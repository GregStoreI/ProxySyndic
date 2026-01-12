package com.solutions.ProxySyndic.model.response;

import com.solutions.ProxySyndic.model.dto.PropertyDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
@ApiModel(value = "PropertyResponse", description = "The Property response")
public class PropertyResponse extends Response {

    @ApiModelProperty(value = "Property Object", position = 1)
    private PropertyDto property;

    public PropertyResponse(ResponseCode responseCode) {
        super(responseCode);
    }

    public PropertyResponse(ResponseCode responseCode, PropertyDto property) {
        super(responseCode);
        this.property = property;
    }

    public PropertyResponse(Response response) {
        super(response);
    }

}

