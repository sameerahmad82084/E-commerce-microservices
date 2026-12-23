package OrderSrvice.ECommerceOrder.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRespDto {
    private String ordId;
    private Long price;
    private String user;
}
