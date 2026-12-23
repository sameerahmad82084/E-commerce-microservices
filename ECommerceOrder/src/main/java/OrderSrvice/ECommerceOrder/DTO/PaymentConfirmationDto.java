package OrderSrvice.ECommerceOrder.DTO;

import lombok.Data;

@Data
public class PaymentConfirmationDto {
    private String ordId;
    private String status;
}
