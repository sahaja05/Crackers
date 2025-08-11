package com.jkcrackers.jkcrackers.Service;

import com.jkcrackers.jkcrackers.Helper.JsonHelper;
import com.jkcrackers.jkcrackers.Model.ApiPayload;
import com.jkcrackers.jkcrackers.Entity.UserInfo;
import com.jkcrackers.jkcrackers.Repository.IUserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.*;

/**
 * Service class for managing {@link UserInfo} entities.
 * This service provides methods for reading, filtering, and inserting user data.
 * It uses the {@link IUserInfo} repository interface to interact with the database
 * and processes the data to create appropriate {@link ApiPayload} responses.
 */
@Service
public class UserInfoService {

    @Autowired
    private IUserInfo iUserInfo; // Repository for user data operations

    ApiPayload payload = new ApiPayload(); //// Payload object for API responses

    /**
     * Inserts or updates user data in the database.
     * This method inserts a new user record or updates an existing one based on the provided {@link UserInfo} object.
     * If the user ID is present, it attempts to update the user; otherwise, it inserts a new user.
     *
     * @param userInfo The {@link UserInfo} object to be inserted or updated.
     * @return An {@link ApiPayload} indicating the result of the operation (created, updated, or error).
     */
    public ApiPayload insertUserData(UserInfo userInfo) {
        UUID id = userInfo.getId();
        String resultString = "";
        String responseObject;
        try {
            if(id!=null) {
                Optional<UserInfo> userInfo1 = iUserInfo.findById(id);
                UserInfo newUser = null;
                if(userInfo1.isPresent()) {
                    newUser = userInfo1.get();
                    iUserInfo.save(newUser);
                    responseObject = JsonHelper.serialize(newUser);
                    payload.setResponseObject(responseObject);
                    resultString = "updated";
                } else {
                    payload.setResponseMessage("Invalid input");
                    payload.setStatusCode(HttpStatus.FORBIDDEN);
                    return payload;
                }
            }
            else {
                userInfo.setId(new UUID(8, 4));
                UserInfo newUser = iUserInfo.save(userInfo);
                responseObject = JsonHelper.serialize(newUser);
                payload.setResponseObject(responseObject);
                resultString = "inserted";
            }
            switch (resultString) {
                case "inserted":
                    payload.setResponseMessage("inserted successfully");
                    payload.setStatusCode(HttpStatus.CREATED);
                    break;
                case "updated":
                    payload.setResponseMessage("updated successfully");
                    payload.setStatusCode(HttpStatus.OK);
                    break;
                default:
                    payload.setResponseMessage("Not found");
                    payload.setStatusCode(HttpStatus.NOT_FOUND);
                    break;
            }
        } catch (Exception exception) {
            payload.setResponseMessage("internal server error"+exception.getMessage());
            payload.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return payload;
    }

    /**
     * Reads all user data from the database.
     * This method retrieves all {@link UserInfo} records from the database. If no users are found,
     * it returns a NOT_FOUND status with a message. If users are found, it serializes the list and
     * returns it in the payload with an OK status.
     *
     * @return An {@link ApiPayload} containing the serialized list of users or a message if no users are found.
     */
    public ApiPayload readUserData() {
        try {
            List<UserInfo> users = iUserInfo.findAll();
            if(users.isEmpty()) {
                payload.setResponseMessage("No users found");
                payload.setStatusCode(HttpStatus.NOT_FOUND);
            }
           else {
                String responseObject = JsonHelper.serialize(users);
                payload.setResponseObject(responseObject);
                payload.setResponseMessage("fetched sucessfully");
                payload.setStatusCode(HttpStatus.OK);
            }
        } catch(Exception exception) {
            payload.setResponseMessage("internal server error"+exception.getMessage());
            payload.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return payload;
    }

     /**
     * Reads filtered user data based on the provided {@link UserInfo} criteria.
     * This method retrieves user data from the database based on various filter criteria such as ID
     * and mobile number. Depending on the criteria provided, it returns a filtered list of users or all users.
     *
     * @param userInfo  The {@link UserInfo} object containing filter criteria.
     * @return An {@link ApiPayload} containing the serialized list of users or a message if no users are found.
     */
    public ApiPayload readFilteredData(UserInfo userInfo) {

        UUID id = userInfo.getId();
        String mobile = userInfo.getMobileNumber();
        List<UserInfo> userslist = new ArrayList<>();
        try {
            UserInfo user =null;
            if (id!=null && mobile!=null) {
                 user = iUserInfo.findByIdAndMobileNumber(id, mobile);
                 userslist.add(user);
            }
            else if (id!=null && mobile==null) {
                Optional<UserInfo> optionalUser = iUserInfo.findById(id);
                user = optionalUser.get();
                userslist.add(user);
            }
            else if(mobile!=null && id==null){
                user = iUserInfo.findByMobileNumber(mobile);
                userslist.add(user);
            } else {
                userslist = iUserInfo.findAll();
            }
            if(!userslist.isEmpty()) {
                payload.setRequestObject(JsonHelper.serialize(userslist));
                payload.setResponseMessage("Fetched successfully");
                payload.setStatusCode(HttpStatus.OK);
                payload.setTransactionUser(user.getId().toString());
            }
            else {
                payload.setResponseMessage("Not found");
                payload.setStatusCode(HttpStatus.NOT_FOUND);
            }
        } catch (Exception exception) {
            payload.setResponseMessage("Internal server error"+exception.getMessage());
            payload.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return payload;
    }
}


