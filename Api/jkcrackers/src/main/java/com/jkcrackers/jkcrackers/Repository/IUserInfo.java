package com.jkcrackers.jkcrackers.Repository;

import com.jkcrackers.jkcrackers.Entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

/**
 * Repository interface for managing {@link UserInfo} entities.
 * This interface extends {@link JpaRepository} to provide CRUD operations
 * and custom query methods for the {@link UserInfo} entity.
 */
@Repository
public interface IUserInfo extends JpaRepository<UserInfo, UUID> {

    /**
     * Checks if a user exists by their unique identifier.
     * @param id The unique identifier (UUID) of the user.
     * @return {@code true} if a user with the specified ID exists, {@code false} otherwise.
     */
    public boolean existsById(UUID id);

    /**
     * Retrieves a {@link UserInfo} entity by its mobile number.
     * @param mobileNumber The mobile number of the user to find.
     * @return The {@link UserInfo} entity with the specified mobile number, or {@code null} if no user is found.
     */
    public UserInfo findByMobileNumber(String mobileNumber);

    /**
     * Retrieves a {@link UserInfo} entity by its unique identifier and mobile number.
     * @param id  The unique identifier (UUID) of the user.
     * @param mobileNUmber The mobile number of the user.
     * @return The {@link UserInfo} entity with the specified ID and mobile number, or {@code null} if no user is found.
     */
    public UserInfo findByIdAndMobileNumber(UUID id, String mobileNUmber);

}
