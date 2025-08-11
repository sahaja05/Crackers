package com.jkcrackers.jkcrackers.Controller;

import com.jkcrackers.jkcrackers.Model.ApiPayload;
import com.jkcrackers.jkcrackers.Service.ProductInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.models.annotations.OpenAPI31;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for managing product information.
 * This controller handles HTTP requests related to product information.
 * It provides endpoints for retrieving, updating, and managing product details.
 */
@RestController
@RequestMapping("/products")
@Validated
@OpenAPI31
@Tag(name = "Product Info Controller", description = "Endpoints for Managing product information")
public class ProductInfoController {

    @Autowired
    private ProductInfoService productInfoService; // Service reference for product data operations

    /**
     * Endpoint to get all product data.
     * @param payload ApiPayload containing request information.
     * @return ApiPayload with a list of all products.
     */
    @PostMapping("/list")
    @Operation(summary = "Get Products list", description = "Fetches list of products")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Products fetched successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiPayload.class))),
            @ApiResponse(responseCode = "404", description = "No products found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiPayload.class)))
    })
    public ApiPayload getProducts(@Valid @RequestBody ApiPayload payload) {
        return productInfoService.readAllProducts();
    }
}
