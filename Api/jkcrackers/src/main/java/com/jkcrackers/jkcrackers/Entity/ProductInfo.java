package com.jkcrackers.jkcrackers.Entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

/**
 * This class maps to product_info in the database.It includes
 * fields with annotations that specify how these fields are
 * mapped to columns in the database table.
 */
@Entity
@Table(name="product_info")
@Getter
@Setter
@NoArgsConstructor
public class ProductInfo {

    /**
     * The unique identifier for the product.
     * This field is auto-generated and serves as primary key.
     * This field is mapped to the 'uid' column in the database.
     */
    @Id
    @Column(name="uid")
    @JsonProperty("id")
    private UUID id = new UUID(8,4);

    /**
     * The title of the entity .
     * This field is mapped to the "title" column in the database, and it cannot be null.
     */
    @Column(name="title", nullable = false)
    @NotNull
    @JsonProperty("title")
    private String title;

    /**
     * A description for the entity.
     * This field is mapped to the "description" column in the database.
     */
    @Column(name = "description")
    @JsonProperty("description")
    private String description;

    /**
     * The quantity of the entity.
     * This field is mapped to the "quantity" column in the database.
     */
    @Column(name = "quantity")
    @JsonProperty("quantity")
    private String quantity;

    /**
     * The cost per unit for the entity.
     * This field is mapped to the "per_unit_cost" column in the database.
     */
    @Column(name = "per_unit_cost")
    @JsonProperty("perUnitCost")
    private String perUnitCost;

    /**
     * The default discount for the entity.
     * This field is mapped to the "default_discount" column in the database.
     */
    @Column(name = "default_discount")
    @JsonProperty("defaultDiscount")
    private String defaultDiscount;

    /**
     * The image URL or path for the entity.
     * This field is mapped to the "image" column in the database
     */
    @Column(name = "image")
    @JsonProperty("Image")
    private String Image;

    /**
     * The available quantity of the entity in stock.
     * This field is mapped to the "available_quantity" column in the database.
     */
    @Column(name = "available_quantity")
    @JsonProperty("availableQuantity")
    private String availableQuantity;

    /**
     * The date and time when product is created.
     * This field is mapped to the 'created_date' column in the database.
     */
    @Column(name = "created_date")
    @JsonProperty("createdDate")
    private String createdDate;

    /**
     * The user who created product entity.
     * This field is mapped to the 'created_by' column in the database.
     */
    @Column(name = "created_by")
    @JsonProperty("createdBy")
    private String createdBy;

    /**
     * The date and time when the product was last updated.
     * This field is mapped to the 'updated_date' column in the database.
     */
    @Column(name = "updated_Date")
    @JsonProperty("updatedDate")
    private String updatedDate;

    /**
     * The user that last updated product entity.
     * This field is mapped to the 'updated_by' column in the database.
     */
    @Column(name = "updated_By")
    @JsonProperty("updatedD")
    private String updatedBy;

    /**
     * Additional JSON data associated with user.
     * This field is mapped to the 'json_data' column in the database.
     */
    @Column(name = "json_data")
    @JsonProperty("jsonData")
    private String jsonData;

}
