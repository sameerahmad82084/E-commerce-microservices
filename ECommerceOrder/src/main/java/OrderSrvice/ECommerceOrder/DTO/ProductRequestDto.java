package OrderSrvice.ECommerceOrder.DTO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class ProductRequestDto {
    private List<Long> prodId;
}
