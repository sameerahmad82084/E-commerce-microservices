package OrderSrvice.ECommerceOrder.Services;

import OrderSrvice.ECommerceOrder.Client.ProductClient;
import OrderSrvice.ECommerceOrder.DTO.ProductRequestDto;
import OrderSrvice.ECommerceOrder.Models.Enum.OrderStatus;
import OrderSrvice.ECommerceOrder.Models.Items;
import OrderSrvice.ECommerceOrder.Models.Order;
import OrderSrvice.ECommerceOrder.OrderException.ProductNotFoundException;
import OrderSrvice.ECommerceOrder.OrderException.UserNotFoundException;
import OrderSrvice.ECommerceOrder.Repositories.ItemRepo;
import OrderSrvice.ECommerceOrder.Repositories.OrderRepo;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderService {
    private JwtDecoder jwtDecoder;
    private OrderRepo orderRepo;
    private ItemRepo itemRepo;
    private ProductClient productClient;
    public OrderService(OrderRepo orderRepo,ProductClient productClient,JwtDecoder jwtDecoder,ItemRepo itemRepo){
        this.productClient=productClient;
        this.orderRepo=orderRepo;
        this.jwtDecoder=jwtDecoder;
        this.itemRepo=itemRepo;

    }
    private Order createOrder(List<Items>items,String token){
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Jwt jwt =jwtDecoder.decode(token);
        String userId=jwt.getSubject();
        String OrderId= UUID.randomUUID().toString();
        long price=0L;
        for(Items it:items){
            price+=(long)it.getPrice();
        }
        Order order=new Order();
        order.setUserId(userId);
        order.setOrdId(OrderId);
        order.setPrice(price);
        order.setOrderStatus(OrderStatus.PENDING);
        order=orderRepo.save(order);

        return order;

    }
    public String addOrder(ProductRequestDto product,String token) throws UserNotFoundException, ProductNotFoundException {
        List<Items>items=productClient.getRealProducts(product,token);
        if(!(items.size()==product.getProdId().size())){
            throw new ProductNotFoundException("some_product_not_found");
        }
        Order order=createOrder(items,token);
        order=orderRepo.save(order);
        for(Items it:items){
            it.setO_num(order);
        }
        itemRepo.saveAll(items);
        return order.getOrdId();
    }
    public Order getOrder(String ordId) throws ProductNotFoundException {
        Optional<Order>order=orderRepo.findByOrdId(ordId);
        if(order.isEmpty()){
            throw new ProductNotFoundException("order not found");
        }

        return order.get();
    }
    public void placeOrder(String orderId){
        Optional<Order>order=orderRepo.findByOrdId(orderId);
        order.get().setOrderStatus(OrderStatus.SUCCESS);
        orderRepo.save(order.get());
    }
    public List<Order>getAllOrder(List<Long>ordersId){
        return null;
    }
}
