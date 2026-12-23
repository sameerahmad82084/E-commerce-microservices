package OrderSrvice.ECommerceOrder.Controllers;
import OrderSrvice.ECommerceOrder.DTO.OrderRespDto;
import OrderSrvice.ECommerceOrder.DTO.OrdRespDto;
import OrderSrvice.ECommerceOrder.DTO.PaymentConfirmationDto;
import OrderSrvice.ECommerceOrder.DTO.ProductRequestDto;
import OrderSrvice.ECommerceOrder.Models.Order;
import OrderSrvice.ECommerceOrder.OrderException.ProductNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.UserNotFoundException;
import OrderSrvice.ECommerceOrder.Services.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {
    private OrderService orderService;
    public OrderController(OrderService orderService){
        this.orderService=orderService;
    }

    @GetMapping("get/{id}")
    public ResponseEntity<OrderRespDto>getByOrdId(@PathVariable("id") String ordId) throws ProductNotFoundException {
        Order order=orderService.getOrder(ordId);
        OrderRespDto respDto=new OrderRespDto();
        respDto.setOrdId(order.getOrdId());
        respDto.setPrice(order.getPrice());
        respDto.setUser(order.getUserId());
        return new ResponseEntity<>(respDto,HttpStatus.OK);
    }
    @PostMapping("/createOrder")
    public ResponseEntity<String>createOrder(
            @RequestBody ProductRequestDto product
            ,@RequestHeader("Authorization") String token
    ) throws UserNotFoundException, ProductNotFoundException {
        String ordNo=orderService.addOrder(product,token);
        return new ResponseEntity<>(ordNo, HttpStatus.OK);
    }

    @PostMapping("/notify")
     public ResponseEntity<String>paymentConf(@RequestBody PaymentConfirmationDto paymentConfirmationDto){
        orderService.placeOrder(paymentConfirmationDto.getOrdId());
     return new ResponseEntity<>("success",HttpStatus.OK);
}


}
