package OrderSrvice.ECommerceOrder.DTO;

import lombok.Data;

@Data
public class OrdRespDto {
    private String ordId;
    private Long price;
    private String user;
}
