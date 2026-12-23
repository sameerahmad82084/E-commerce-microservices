package OrderSrvice.ECommerceOrder.Repositories;


import OrderSrvice.ECommerceOrder.Models.DeliveryAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface DeliveryAddressRepository extends JpaRepository<DeliveryAddress, Long> {

    Optional<DeliveryAddress> findByOrder_OrdId(String ordId);
}