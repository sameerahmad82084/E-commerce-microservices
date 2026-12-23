package OrderSrvice.ECommerceOrder.ControllerAdvicer;

import OrderSrvice.ECommerceOrder.OrderException.AddressNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.OrderNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.ProductNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerAdviser {
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<String> productNotFoundResponse(Exception e){
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);

    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String>userNotFoundResponse(Exception e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.UNAUTHORIZED);
    }
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<String>orderNotFound(Exception e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(AddressNotFoundException.class)
    public ResponseEntity<String>addressNotFound(Exception e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
    }

}
