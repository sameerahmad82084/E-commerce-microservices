package OrderSrvice.ECommerceOrder.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponseDto {
    private double price;
    private String name;
    private Long id;
    private String CategoryName;
    private String title;
    private String description;
}
