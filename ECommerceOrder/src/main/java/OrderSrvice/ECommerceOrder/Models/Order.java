package OrderSrvice.ECommerceOrder.Models;

import OrderSrvice.ECommerceOrder.Models.Enum.OrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;
@Getter
@Setter
@Entity(name="orders")
public class Order extends BaseModel{
    private String ordId;
    private String userId;
    private Long price;
    @OneToMany(mappedBy = "o_num")
    private List<Items>products;
    @Enumerated(EnumType.ORDINAL)
    @EnumeratedValue
    private OrderStatus orderStatus;
    @OneToOne(mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private DeliveryAddress deliveryAddress;
}
