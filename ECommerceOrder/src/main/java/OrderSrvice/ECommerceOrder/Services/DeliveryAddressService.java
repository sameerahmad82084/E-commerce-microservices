package OrderSrvice.ECommerceOrder.Services;
import OrderSrvice.ECommerceOrder.DTO.DeliveryAddressResponseDto;
import OrderSrvice.ECommerceOrder.OrderException.AddressNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.OrderNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.UserNotFoundException;

public interface DeliveryAddressService {

    DeliveryAddressResponseDto attachAddress(
            String ordId,
            Long addressId,
            String token
    ) throws OrderNotFoundException, UserNotFoundException;

    DeliveryAddressResponseDto getDeliveryAddress(String ordId) throws AddressNotFoundException;
}
