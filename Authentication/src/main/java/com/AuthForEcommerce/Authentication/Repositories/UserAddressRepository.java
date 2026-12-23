package com.AuthForEcommerce.Authentication.Repositories;


import com.AuthForEcommerce.Authentication.Models.UserAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserAddressRepository
        extends JpaRepository<UserAddress, Long> {

    List<UserAddress> findAllByUser_Id(Long userId);

    Optional<UserAddress> findByIdAndUser_Id(
            Long addressId,
            Long userId
    );

    boolean existsByUser_Id(Long userId);

    @Modifying
    @Query("""
        UPDATE UserAddress a
        SET a.defaultAddress = false
        WHERE a.user.id = :userId
        """)
    void clearDefaultAddress(@Param("userId") Long userId);
}

