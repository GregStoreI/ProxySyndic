package com.solutions.ProxySyndic.service.impl;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import com.solutions.ProxySyndic.model.response.ProxySyndicResponse;
import com.solutions.ProxySyndic.model.response.PropertyResponse;
import com.solutions.ProxySyndic.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.solutions.ProxySyndic.model.response.ResponseCode;
import com.solutions.ProxySyndic.service.PropertyService;
import com.solutions.ProxySyndic.model.dto.PropertyDto;
import com.solutions.ProxySyndic.domain.Property;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.StringUtils;
import lombok.extern.slf4j.Slf4j;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Slf4j
@Service
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;

	@Autowired
	public PropertyServiceImpl(PropertyRepository propertyRepository) {
		this.propertyRepository = propertyRepository;
	}

	@Override
	public ProxySyndicResponse createProperty(@NotNull PropertyDto propertyDto) {

		if (propertyRepository.findByUnitNumber(propertyDto.getUnitNumber()).isPresent()) {
			log.debug("Property {} not created :: duplicate email address", propertyDto.getUnitNumber());
			return new ProxySyndicResponse((ResponseCode.DUPLICATE_UNIT_NUMBER));
		}
		Property property = new Property(propertyDto);
		property = propertyRepository.save(property);
		log.debug("Property {} successfully created", propertyDto);
		//sendRegistrationEmail(propertyDto);
		propertyDto = new PropertyDto(property);
		PropertyResponse response = new PropertyResponse(ResponseCode.CREATED);
		response.setProperty(propertyDto);

		return new ProxySyndicResponse(response);
	}

	@Override
	public Optional<Property> getPropertyByUnitNumber(@NotNull String unitNumber) {
    	if (unitNumber != null || !unitNumber.isEmpty()){
    		Optional<Property> Property = propertyRepository.findByUnitNumber(unitNumber);
    		log.debug("Property: {} ", unitNumber + "has been successfully found!");
			return Property;
		}
    	log.debug("Property: {} ", unitNumber + "could not be found!");
		return null;
	}

	@Override
	public Collection<Property> getAllProperties(int limit) {

		List<Property> properties = propertyRepository.findAll(of(0, limit)).toList();
		if (properties.size() == 0){
			log.debug("Server could not return the list of properties registered for MMS");
		}
		log.debug("Server is returning the list of all properties available");
		return properties;
	}

	@Override
	public ProxySyndicResponse editProperty(@NotNull String unitNumber, @NotNull PropertyDto propertyDto) {

		Optional<Property> initProperty = propertyRepository.findByUnitNumber(unitNumber);

		if (initProperty != null || !initProperty.isPresent()){
			 Property property = initProperty.get();
			 if (StringUtils.isNotBlank(initProperty.get().getUnitNumber())) {
				 property.setName(propertyDto.getName());
			 }
			 if (StringUtils.isNotBlank(initProperty.get().getType())) {
				 property.setType(propertyDto.getPropertyType());
			 }
			 if (StringUtils.isNotBlank(initProperty.get().getUnitNumber())) {
				 if (!StringUtils.equalsIgnoreCase(property.getUnitNumber(), initProperty.get().getUnitNumber()) && propertyRepository.findByUnitNumber(property.getUnitNumber()).isPresent()) {
					 log.debug("Property {} could not be created :: Duplicate email address", initProperty.get().getUnitNumber());
				 }
				 property.setUnitNumber(propertyDto.getUnitNumber());
			 }
			 property = propertyRepository.save(property);
			 PropertyResponse response = new PropertyResponse(ResponseCode.OK);
			 response.setProperty(new PropertyDto(property));

			 return new ProxySyndicResponse(response);
		 }
		log.debug("Property {} doesn't not exist", unitNumber);
		return new ProxySyndicResponse(ResponseCode.USER_EMAIL_NOT_FOUND);
    }

	@Override
	public String setPropertyIcon(@NotNull String unitNumber, String imageUrl) {

		Optional<Property> Property = propertyRepository.findByUnitNumber(unitNumber);
		String [] iconList = {"icon-1.png", "icon-2.png, icon-3.png", "icon-4.png"};
		if (unitNumber != null || !unitNumber.isEmpty()){
			log.info("Property: {} ", unitNumber + "has been successfully found!");
			Property.get().setImageUrl(imageUrl);
			return ServletUriComponentsBuilder.fromCurrentContextPath().path("../resources/images/" + iconList[new Random().nextInt(4)]).toUriString();
		}
		return null;
	}

	@Override
	public Boolean deletePropertyByEmail(@NotNull String unitNumber, Long id) {

    	Optional<Property> Property = propertyRepository.findByUnitNumber(unitNumber);
		if (!Property.isPresent()) {
			log.debug("Property {} doesn't not exist", unitNumber);
			return Boolean.FALSE;
		}
		propertyRepository.deleteById(id);
		log.debug("Property {} has been successfully deleted", unitNumber);
		return Boolean.TRUE;
    }

	private Pageable of(int i, int limit) {
		return of(i, limit);
	}
}
