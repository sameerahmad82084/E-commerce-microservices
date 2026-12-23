package OrderSrvice.ECommerceOrder.Repositories;

import OrderSrvice.ECommerceOrder.Models.Items;
import OrderSrvice.ECommerceOrder.Models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepo extends JpaRepository<Order,Long> {
    @Query(value="Select*from orders where ord_id= :id",nativeQuery = true)
    Optional<Order> findByOrdId(@Param("id")String id);
}
