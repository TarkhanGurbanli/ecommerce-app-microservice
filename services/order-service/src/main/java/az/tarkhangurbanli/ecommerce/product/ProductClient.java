package az.tarkhangurbanli.ecommerce.product;

import az.tarkhangurbanli.ecommerce.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductClient {

    @Value("${application.config.product-url}")
    private String productUrl;

    private final RestTemplate restTemplate;

    public List<PurchaseResponse> purchaseProducts(List<PurchaseRequest> requestBody) {
        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
        headers.set(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);

        HttpEntity<List<PurchaseRequest>> requestEntity = new HttpEntity<>(requestBody, headers);
        ParameterizedTypeReference<List<PurchaseResponse>> responseType = new ParameterizedTypeReference<>() {};
        try {
            ResponseEntity<List<PurchaseResponse>> responseEntity = restTemplate.exchange(
                    productUrl + "/purchase",
                    HttpMethod.POST,
                    requestEntity,
                    responseType
            );
            if (responseEntity.getStatusCode().isError()) {
                throw new BusinessException("An error occurred while processing the products purchase: " + responseEntity.getStatusCode());
            }
            List<PurchaseResponse> body = responseEntity.getBody();
            if (body == null) {
                throw new BusinessException("Product service returned empty response during purchase");
            }
            return body;
        } catch (RestClientResponseException ex) {
            // 4xx/5xx with access to status and response body
            String msg = String.format("Product service error %d %s while purchasing products: %s",
                    ex.getRawStatusCode(), ex.getStatusText(), ex.getResponseBodyAsString());
            throw new BusinessException(msg);
        } catch (RestClientException ex) {
            // IO/errors before getting a response
            throw new BusinessException("Unable to reach product service for purchase request");
        }
    }
}
