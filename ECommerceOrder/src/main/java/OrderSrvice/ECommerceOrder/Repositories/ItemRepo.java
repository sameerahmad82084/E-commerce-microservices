package OrderSrvice.ECommerceOrder.Repositories;

import OrderSrvice.ECommerceOrder.Models.Items;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepo extends JpaRepository<Items,Long> {

}
