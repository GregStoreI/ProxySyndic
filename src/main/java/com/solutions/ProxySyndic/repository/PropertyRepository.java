package com.solutions.ProxySyndic.repository;

import java.util.Optional;
import com.solutions.ProxySyndic.domain.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long>{

    Optional<Property> findByUnitNumber(String unit_number);

}
