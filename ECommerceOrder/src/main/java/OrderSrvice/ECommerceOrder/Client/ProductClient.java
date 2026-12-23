package OrderSrvice.ECommerceOrder.Client;

import OrderSrvice.ECommerceOrder.DTO.ProductRequestDto;
import OrderSrvice.ECommerceOrder.DTO.ProductResponseDto;
import OrderSrvice.ECommerceOrder.Models.Items;
import OrderSrvice.ECommerceOrder.OrderException.ProductNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.UserNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
@Component
public class ProductClient {
    private RestTemplate restTemplate;
    @Value("${ProductServiceUrl}")
    private String productUrl;

    public ProductClient(RestTemplate template) {
        restTemplate = template;
    }
    private Items covert(ProductResponseDto pr){
        Items item=new Items();
        item.setName(pr.getName());
        item.setPrice(pr.getPrice());
        return item;
    }

    public List<Items> getRealProducts(ProductRequestDto product, String token) throws UserNotFoundException, ProductNotFoundException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        headers.setContentType(MediaType.APPLICATION_JSON);
        List<Items> items=new ArrayList<>();
        ResponseEntity<ProductResponseDto[]> products=new ResponseEntity<>(HttpStatus.NO_CONTENT);
        HttpEntity<ProductRequestDto> entity = new HttpEntity<>(product, headers);
        try {
            products = restTemplate.exchange(
                    productUrl+"GetAllById",
                    HttpMethod.POST,
                    entity,
                    ProductResponseDto[].class);
        } catch (HttpStatusCodeException e) {
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                throw new UserNotFoundException("Please login");
            }
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new ProductNotFoundException("product_not_found");

            }
            else {
                throw new ProductNotFoundException("something wrong");
            }
        }
        assert products.getBody() != null;
        for(ProductResponseDto pr:products.getBody()){
            items.add(covert(pr));
        }
        return items;
    }
}
