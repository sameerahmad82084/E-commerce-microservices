package OrderSrvice.ECommerceOrder.Controllers;


import OrderSrvice.ECommerceOrder.DTO.*;

import OrderSrvice.ECommerceOrder.OrderException.AddressNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.OrderNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.UserNotFoundException;
import OrderSrvice.ECommerceOrder.Services.DeliveryAddressService;
import OrderSrvice.ECommerceOrder.Services.DeliveryAddressServiceImpl;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("Deliveries")
public class DeliveryAddressController {

    private final DeliveryAddressService deliveryAddressService;
    public DeliveryAddressController(DeliveryAddressServiceImpl deliveryAddressService){
        this.deliveryAddressService=deliveryAddressService;
    }
    // Attach selected address to an existing order
    @PostMapping("attach/{ordId}")
    public ResponseEntity<DeliveryAddressResponseDto> attachAddress(
            @PathVariable String ordId,
            @RequestBody AttachDeliveryAddressRequest request,
            @RequestHeader("Authorization") String token) throws OrderNotFoundException, UserNotFoundException {

        DeliveryAddressResponseDto response =
                deliveryAddressService.attachAddress(
                        ordId,
                        request.getAddressId(),
                        token
                );

        return ResponseEntity.ok(response);
    }

    // Get saved delivery address for an order
    @GetMapping("/{ordId}/delivery-address")
    public ResponseEntity<DeliveryAddressResponseDto> getAddress(
            @PathVariable String ordId) throws AddressNotFoundException {

        return ResponseEntity.ok(
                deliveryAddressService.getDeliveryAddress(ordId)
        );
    }
    public void placeOrder(@RequestBody PaymentConfirmationDto request){

    }
}