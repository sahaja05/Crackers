package com.jkcrackers.jkcrackers.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;

/**
 * Represents the payload for API requests and responses.
 * This class is used to encapsulate the data sent in API requests and responses,
 * including the request and response objects, status code, and additional metadata
 * such as response messages and filters.
 *
 * fields are serialized to and deserialized from JSON using the field as key.
 */
@Getter
@Setter
@NoArgsConstructor
public class ApiPayload {

    /**
     * The object representing the request data.
     */
    @JsonProperty("RequestObject")
    private String RequestObject;

    /**
     * The object representing the response data.
     */
    @JsonProperty("ResponseObject")
    private String ResponseObject;

    /**
     * A message providing additional information about the response.
     */
    @JsonProperty("ResponseMessage")
    private String ResponseMessage;

    /**
     * The status code indicating the outcome of the request.
     */
    @JsonProperty("StatusCode")
    private HttpStatusCode StatusCode;

    /**
     * A filter used for filtering the results or actions related to the API request.
     */
    @JsonProperty("Filter")
    private String Filter;

    /**
     * The user associated with the transaction.
     * Defaults to "SYSTEM" if not provided.
     */
    @JsonProperty("TransactionUser")
    private String TransactionUser = "SYSTEM";
}
