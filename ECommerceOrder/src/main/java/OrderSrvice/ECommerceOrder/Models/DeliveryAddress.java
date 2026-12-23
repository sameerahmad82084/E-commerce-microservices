package OrderSrvice.ECommerceOrder.Models;



import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "delivery_addresses")
@Getter
@Setter
public class DeliveryAddress extends BaseModel {
    private Long sourceAddressId;
    private String fullName;
    private String phoneNumber;
    private String houseNumber;
    private String street;
    private String area;
    private String landmark;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    @OneToOne
    @JoinColumn(name = "order_id", unique = true, nullable = false)
    private Order order;
}
