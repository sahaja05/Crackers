package com.jkcrackers.jkcrackers.Service;

import com.jkcrackers.jkcrackers.Entity.ProductInfo;
import com.jkcrackers.jkcrackers.Helper.JsonHelper;
import com.jkcrackers.jkcrackers.Model.ApiPayload;
import com.jkcrackers.jkcrackers.Repository.IProductInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service class for managing {@link ProductInfo} entities.
 * This service provides methods for performing CRUD operations on product data.
 * It uses the {@link IProductInfo} repository interface to interact with the database
 * and processes the data to create appropriate {@link ApiPayload} responses.
 */
@Service
public class ProductInfoService {

    @Autowired
    private IProductInfo iProductInfo;

    ApiPayload payload = new ApiPayload();  // Repository for product data operations

    /**
     * Reads all product data from the database.
     * This method retrieves all {@link ProductInfo} records from the database. If no products are found,
     * it returns a NOT_FOUND status with a message. If products are found, it serializes the list and
     * returns it in the payload with an OK status.
     *
     * @return An {@link ApiPayload} containing the serialized list of products or a message if no products are found.
     */
    public ApiPayload readAllProducts() {
        List<ProductInfo> productInfoList = iProductInfo.findAll();
        try {
            if(productInfoList.isEmpty()) {
                payload.setResponseMessage("Not found");
                payload.setStatusCode(HttpStatus.NOT_FOUND);
            } else {
                String responseObject = JsonHelper.serialize(productInfoList);
                payload.setResponseObject(responseObject);
                payload.setResponseMessage("Fetched successfully");
                payload.setStatusCode(HttpStatus.OK);
            }
        } catch (Exception exception) {
            payload.setResponseMessage("Internal server error"+exception.getMessage());
            payload.setStatusCode(HttpStatus.OK);
        }
        return payload;
    }
}
