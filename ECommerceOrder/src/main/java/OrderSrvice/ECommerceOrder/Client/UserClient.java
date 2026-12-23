package OrderSrvice.ECommerceOrder.Client;
import OrderSrvice.ECommerceOrder.DTO.AuthAddressResponseDto;
import OrderSrvice.ECommerceOrder.OrderException.UserNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
@Component
public class UserClient {
    private String userServiceUrl;
    private RestTemplate restTemplate;
    public UserClient(@Value("${userServiceUrl}") String userServiceUrl, RestTemplate restTemplate){
        this.userServiceUrl=userServiceUrl;
        this.restTemplate=restTemplate;
    }
    public AuthAddressResponseDto getUserAddress(Long userId,String token) throws UserNotFoundException {
        HttpHeaders headers=new HttpHeaders();
        headers.set("Authorization",token);
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Void> entity=new HttpEntity<>(headers);
        new ResponseEntity<>(HttpStatus.NO_CONTENT);
        ResponseEntity<AuthAddressResponseDto>response;
        try{
            response=restTemplate.exchange(
                    userServiceUrl+"/"+userId,
                    HttpMethod.GET,
                    entity,
                    AuthAddressResponseDto.class
            );
        } catch(HttpStatusCodeException e){
            if(e.getStatusCode()==HttpStatus.UNAUTHORIZED){
                throw new UserNotFoundException("user not authorized");
            }
            if(e.getStatusCode()==HttpStatus.NOT_FOUND){
                throw new UserNotFoundException("user not found");
            }
            else{
                throw new UserNotFoundException("something wrong happen in user service->"+e.getStatusCode());
            }

        }
        return response.getBody();
    }

}
