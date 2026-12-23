package OrderSrvice.ECommerceOrder.Services;
import OrderSrvice.ECommerceOrder.Client.UserClient;
import OrderSrvice.ECommerceOrder.DTO.*;
import OrderSrvice.ECommerceOrder.Models.DeliveryAddress;
import OrderSrvice.ECommerceOrder.Models.Order;
import OrderSrvice.ECommerceOrder.OrderException.AddressNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.OrderNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.UserNotFoundException;
import OrderSrvice.ECommerceOrder.Repositories.DeliveryAddressRepository;
import OrderSrvice.ECommerceOrder.Repositories.OrderRepo;
import jakarta.transaction.Transactional;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

@Service
public class DeliveryAddressServiceImpl implements DeliveryAddressService {

   private UserClient userClient;

    private final OrderRepo ordersRepository;

    private final DeliveryAddressRepository deliveryAddressRepository;

    public DeliveryAddressServiceImpl(DeliveryAddressRepository deliveryAddressRepository,OrderRepo orderRepo,UserClient userClient){
        this.deliveryAddressRepository=deliveryAddressRepository;
        this.ordersRepository=orderRepo;
        this.userClient=userClient;
    }

    @Override
    @Transactional
    public DeliveryAddressResponseDto attachAddress(String ordId, Long addressId, String token) throws OrderNotFoundException, UserNotFoundException {

        // 1. Find the order
        Order order = ordersRepository.findByOrdId(ordId)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found"));
       // getting address by calling user service
        AuthAddressResponseDto address = userClient.getUserAddress(addressId,token);


        // 4. Copy address into Order Service entity
        DeliveryAddress deliveryAddress =
                new DeliveryAddress();

        deliveryAddress.setSourceAddressId(address.getId());
        deliveryAddress.setFullName(address.getFullName());
        deliveryAddress.setPhoneNumber(address.getPhoneNumber());
        deliveryAddress.setHouseNumber(address.getHouseNumber());
        deliveryAddress.setStreet(address.getStreet());
        deliveryAddress.setArea(address.getArea());
        deliveryAddress.setLandmark(address.getLandmark());
        deliveryAddress.setCity(address.getCity());
        deliveryAddress.setState(address.getState());
        deliveryAddress.setPostalCode(address.getPostalCode());
        deliveryAddress.setCountry(address.getCountry());

        // 5. Set relationship
        deliveryAddress.setOrder(order);
        order.setDeliveryAddress(deliveryAddress);

        // 6. Save snapshot
        deliveryAddressRepository.save(deliveryAddress);

        // 7. Return response
        return mapToResponse(deliveryAddress);
    }

    @Override
    public DeliveryAddressResponseDto getDeliveryAddress(String ordId) throws AddressNotFoundException {

        DeliveryAddress address = deliveryAddressRepository
                        .findByOrder_OrdId(ordId)
                        .orElseThrow(() ->
                                new AddressNotFoundException(
                                        "Delivery address not found"));

        return mapToResponse(address);
    }

    private DeliveryAddressResponseDto mapToResponse(DeliveryAddress address) {

        DeliveryAddressResponseDto dto =
                new DeliveryAddressResponseDto();

        dto.setId(address.getId());
        dto.setSourceAddressId(address.getSourceAddressId());
        dto.setFullName(address.getFullName());
        dto.setPhoneNumber(address.getPhoneNumber());
        dto.setHouseNumber(address.getHouseNumber());
        dto.setStreet(address.getStreet());
        dto.setArea(address.getArea());
        dto.setLandmark(address.getLandmark());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setPostalCode(address.getPostalCode());
        dto.setCountry(address.getCountry());

        return dto;
    }

}
