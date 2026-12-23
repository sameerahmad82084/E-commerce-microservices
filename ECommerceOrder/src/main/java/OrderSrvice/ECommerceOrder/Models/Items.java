package OrderSrvice.ECommerceOrder.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Items extends BaseModel{
    private String name;
    private double price;
    @ManyToOne
    private Order o_num;
}
