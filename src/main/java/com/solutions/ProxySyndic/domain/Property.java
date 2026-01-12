package com.solutions.ProxySyndic.domain;

import com.solutions.ProxySyndic.model.dto.PropertyDto;
import io.swagger.annotations.ApiModelProperty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Builder
@Table(name = "Property")
@NoArgsConstructor
@AllArgsConstructor
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "owner_id")
    private String ownerId;

    @Column(name = "unit_number")
    private String unitNumber;

    @Column(name = "name")
    private String name;

    @Column(name = "type")
    private String type;

    @Column(name = "size")
    private String size;

    @Column(name = "created_at")
    private LocalDateTime created_at;

    @Column(name = "imageUrl")
    private String imageUrl;


    public Property(String unitNumber, String name, String type, String size, LocalDateTime created_at, String imageUrl) {
        this.unitNumber = unitNumber;
        this.name = name;
        this.type = type;
        this.size = size;
        this.created_at = created_at;
        this.imageUrl = imageUrl;
    }

    public Property(@NotNull PropertyDto propertyDto) {
        this.unitNumber = unitNumber;
        this.name = name;
        this.type = type;
        this.size = size;
        this.created_at = created_at;
        this.imageUrl = imageUrl;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    public void setUnitNumber(String unitNumber) {
        this.unitNumber = unitNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
