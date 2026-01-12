package com.solutions.ProxySyndic.model.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "The general response object", description = "The general response object")
public class ProxySyndicResponse {

	@ApiModelProperty(value = "The Response object", position = 1)
    private Response response;

	public ProxySyndicResponse(ResponseCode responseCode) {
		this.response = new Response(responseCode);
	}

	public ProxySyndicResponse(String status, Integer code, String message, Integer httpStatus) {
        this.response = new Response(status, code, message, httpStatus);
    }

	public ProxySyndicResponse(Response response) {
		this.response = response;
	}
}
