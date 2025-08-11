package com.jkcrackers.jkcrackers.Controller;

import com.jkcrackers.jkcrackers.Helper.JsonHelper;
import com.jkcrackers.jkcrackers.Model.ApiPayload;
import com.jkcrackers.jkcrackers.Entity.UserInfo;
import com.jkcrackers.jkcrackers.Service.UserInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.models.annotations.OpenAPI31;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

/**
 * REST controller for managing user information.
 * This controller handles HTTP requests related to user information.
 * It provides endpoints for retrieving, updating, and managing user details.
 */
@RestController
@Validated
@RequestMapping("/userinfo")
@OpenAPI31
@Tag(name = "User Info Controller", description = "Endpoints for managing user information")
public class UserInfoController {

    @Autowired
    private UserInfoService userInfoService;

    /**
     * Home endpoint to return the home view.
     * @return ModelAndView object for the home view.
     */
    @GetMapping("/")
    @Operation(summary = "Get home page", description = "returns home page view.")
    public ModelAndView getHome() {
        ModelAndView modelAndView = new ModelAndView("home");
        return modelAndView ;
    }

    /**
     * Endpoint to store user data.
     * @param payload ApiPayload containing user data to be stored.
     * @return ApiPayload with the response message and status code.
     */
    @PostMapping("/write")
    @Operation(summary = "Store User Data", description = "Stores user data provided in the request body.")
    @ApiResponses(value = {
            @ApiResponse(description = "inserted succesfully",
                    responseCode = "201", content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ApiPayload.class))),
            @ApiResponse(description = "updated successfully",
            responseCode = "200", content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ApiPayload.class))),
            @ApiResponse(description = "Invalid input provided",
                    responseCode = "403", content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ApiPayload.class))),
            @ApiResponse(description = "User not found",
                    responseCode = "404", content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ApiPayload.class)))
    })
    public ApiPayload storeUserData(@Valid @RequestBody ApiPayload payload) {
        String requestObject = payload.getRequestObject();
        UserInfo userInfo= JsonHelper.parse(requestObject, UserInfo.class);
        if(userInfo.getMobileNumber()!=null || userInfo.getMobileNumber().length()==10) {
            return userInfoService.insertUserData(userInfo);
        } else {
            payload.setResponseMessage("Invalid input");
            payload.setStatusCode(HttpStatus.FORBIDDEN);
            return payload;
        }
    }

    /**
     * Endpoint to get all user data.
     * @param payload ApiPayload containing request information.
     * @return ApiPayload with a list of all users.
     */
    @PostMapping("/readList")
    @Operation(summary = "Get User Data List", description = "Fetches a list of all users.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User data fetched successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiPayload.class))),
            @ApiResponse(responseCode = "404", description = "No users found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiPayload.class)))
    })
    public ApiPayload getUserData(@Valid @RequestBody ApiPayload payload) {
        return userInfoService.readUserData();
    }

    /**
     * Endpoint to get filtered user data.
     * @param payload ApiPayload containing filter criteria.
     * @return ApiPayload with filtered user data.
     */
    @PostMapping("/read")
    @Operation(summary = "Get Filtered User Data", description = "Fetches user data based on filter criteria.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Filtered user data fetched successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiPayload.class))),
            @ApiResponse(responseCode = "404", description = "No matching users found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiPayload.class)))
    })
    public ApiPayload getFilteredData(@Valid @RequestBody ApiPayload payload) {
        String filter = payload.getFilter();
        UserInfo userInfo = JsonHelper.parse(filter, UserInfo.class);
        return userInfoService.readFilteredData(userInfo);
    }
}
