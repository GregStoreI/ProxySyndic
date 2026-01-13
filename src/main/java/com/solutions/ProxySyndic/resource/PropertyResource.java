package com.solutions.ProxySyndic.resource;

import com.solutions.ProxySyndic.repository.PropertyRepository;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import com.solutions.ProxySyndic.model.response.ProxySyndicResponse;
import com.solutions.ProxySyndic.model.response.PropertyResponse;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import com.solutions.ProxySyndic.model.exception.BaseException;
import org.springframework.beans.factory.annotation.Autowired;
import com.solutions.ProxySyndic.model.response.Response;
import com.solutions.ProxySyndic.service.PropertyService;
import com.solutions.ProxySyndic.model.dto.PropertyDto;
import com.solutions.ProxySyndic.domain.Property;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import io.swagger.annotations.ApiOperation;
import org.springframework.http.HttpStatus;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import jakarta.validation.Valid;

import java.time.LocalDateTime;
import java.io.IOException;
import java.util.Optional;
import java.util.Locale;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping(PropertyResource.BASE_URL)
@EnableAutoConfiguration
@Api(tags = "Property API", value = "Property API")
@Transactional(rollbackFor = { Exception.class, BaseException.class})

@Controller
public class PropertyResource {

    public static final String BASE_URL = "/api/v1/property";
    private final PropertyService propertyService;

    @Autowired
    public PropertyResource(final PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @ApiOperation(httpMethod = "GET", value = "Get Property", response = PropertyResponse.class)
        @GetMapping("/{unitNumber}")
        public ResponseEntity<?> getPropertyByUnitNumber(@PathVariable("unitNumber") String unitNumber) throws IOException {
            Optional<Property> property = propertyService.getPropertyByUnitNumber(unitNumber);
            log.debug("Server has started to retrieve the Property with the " + unitNumber + " credentials");
            if(unitNumber !=null && !unitNumber.isEmpty()) {
                return  ResponseEntity.ok(
                        Response.builder()
                                .timeStamp(LocalDateTime.now())
                                .data(Map.of("Property", property))
                                .message(unitNumber.toLowerCase(Locale.ROOT))
                                .reason(unitNumber.substring(1,8))
                                .status(HttpStatus.OK)
                                .statusCode(HttpStatus.OK.value())
                                .devMessage("Hello World!")
                                .build()
                );
            }
            return null;
        }

        @ApiOperation(httpMethod = "POST", value = "Create Property", response = PropertyResponse.class)
        @PostMapping("/save")
        @ResponseStatus(HttpStatus.CREATED)
        public ResponseEntity<ProxySyndicResponse> createProperty(@RequestBody @Valid PropertyDto request, @RequestParam @Valid String username) throws IOException {

            log.debug("The user " + username + " has started the signing process");
            if(username !=null && !username.isEmpty()) {
                ProxySyndicResponse response = propertyService.createProperty(request);
                //return new ResponseEntity<>(response, HttpStatus.valueOf(response.getResponse().getStatusCode()));
                return new ResponseEntity<ProxySyndicResponse>(response, HttpStatus.OK);
            }
            return null;
        }

        @ApiOperation(httpMethod = "PUT", value = "Edit Property", response = PropertyResponse.class)
        @PutMapping("/update/{email}")
        public ResponseEntity<?> updateProperty(@PathVariable("email") String email, @RequestBody @Valid PropertyDto request) throws IOException {

            if(email != null && !email.isEmpty()) {
                return ResponseEntity.ok(
                        Response.builder()
                                .timeStamp(LocalDateTime.now())
                                .data(Map.of("Property has been successfully updated", propertyService.editProperty(email, request)))
                                .message(email.toLowerCase(Locale.ROOT))
                                .reason(email.substring(1,9))
                                .status(HttpStatus.OK)
                                .statusCode(HttpStatus.OK.value())
                                .devMessage("Hello World!")
                                .build()
                );
            }
            return null;
        }

        @GetMapping("/list")
        public ResponseEntity<?> listProperties(String username) throws IOException {
            log.info("The user " + username + " has started the signing process");
            if(username !=null && !username.isEmpty()) {
                System.out.println("EndGAME");
                return ResponseEntity.ok(
                        Response.builder()
                                .timeStamp(LocalDateTime.now())
                                .data(Map.of("Property", propertyService.getAllProperties(30)))
                                .message(username.toLowerCase(Locale.ROOT))
                                .reason(username.substring(1,8))
                                .status(HttpStatus.OK)
                                .statusCode(HttpStatus.OK.value())
                                .devMessage("Hello World!")
                                .build()
                );
            }
            return null;
        }

    /*@DeleteMapping("/delete")
    public ResponseEntity<MmsResponse> deleteProperty(@RequestParam("email") String email, @PathVariable("id") Long id) throws IOException {

        if(email !=null && !email.isEmpty()) {
            return (ResponseEntity<MmsResponse>) ResponseEntity.ok(
                    Response.builder()
                            .timeStamp(LocalDateTime.now())
                            .data(Map.of("Property has been deleted", PropertyService.deletePropertyByEmail(email, id)))
                            .message(email.toLowerCase(Locale.ROOT))
                            .reason(email.substring(1,8))
                            .status(HttpStatus.OK)
                            .statusCode(HttpStatus.OK.value())
                            .devMessage("Hello World!")
                            .build()
            );
        }
        return null;
    }

    @GetMapping(path = "/images/{filename}", produces = IMAGE_PNG_VALUE)
    public byte[] getPropertyIcon(@RequestParam("filename") String filename) throws IOException {

        if(filename !=null && !filename.isEmpty()) {
            return Files.readAllBytes(Paths.get(System.getProperty("user/Dell/IT/Projects/mms") + "src/resources/images/" + filename));
        }
        return null;
    }*/
    }

