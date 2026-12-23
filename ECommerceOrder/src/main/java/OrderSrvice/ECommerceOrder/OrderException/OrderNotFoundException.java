package OrderSrvice.ECommerceOrder.OrderException;

public class OrderNotFoundException extends Exception{
    public OrderNotFoundException(String message){
        super(message);
    }
}
