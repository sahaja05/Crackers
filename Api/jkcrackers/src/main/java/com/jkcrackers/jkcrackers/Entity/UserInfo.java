package com.jkcrackers.jkcrackers.Entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * This class maps to user_info in the database.It includes
 * fields with annotations that specify how these fields are
 * mapped to columns in the database table.
 */
@Entity
@Table(name="user_info")
@Getter
@Setter
@NoArgsConstructor
public class UserInfo {

    /**
     * The unique identifier for the user.
     * This field is auto-generated and serves as primary key.
     * This field is mapped to the 'uid' column in the database.
     */
    @Id
    @JsonProperty("id")
    @Column(name="uid")
    private UUID id;

    /**
     * The mobile number of the user.
     * This field must not be null.
     * This field is mapped to the 'mobile_number' column in the database.
     */
    @JsonProperty("mobileNumber")
    @Pattern(regexp = "\\d{10}")
    @Column(name="mobile_number", nullable = false)
    private String mobileNumber;

    /**
     * The address associated with user.
     * This field is mapped to the 'address' column in the database.
     */
    @JsonProperty("address")
    @Column(name="address")
    private String address;

    /**
     * The date and time when user is created.
     * This field is mapped to the 'created_date' column in the database.
     */
    @JsonProperty("createdDate")
    @Column(name="created_date")
    private LocalDateTime  createdDate;

    /**
     * The user who created user entity.
     * This field is mapped to the 'created_by' column in the database.
     */
    @JsonProperty("createdBy")
    @Column(name="created_by")
    private String createdBy;

    /**
     * The date and time when the user was last updated.
     * This field is mapped to the 'updated_date' column in the database.
     */
    @JsonProperty("updatedDate")
    @Column(name="updated_date")
    private LocalDateTime  updatedDate;

    /**
     * The user that last updated user entity.
     * This field is mapped to the 'updated_by' column in the database.
     */
    @JsonProperty("updatedBy")
    @Column(name="updated_by")
    private String updatedBy;

    /**
     * Additional JSON data associated with user.
     * This field is mapped to the 'json_data' column in the database.
     */
    @JsonProperty("jsonData")
    @Column(name="json_data")
    private String jsonData;

}
