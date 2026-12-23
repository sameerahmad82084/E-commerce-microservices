package com.AuthForEcommerce.Authentication.Models;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@Entity
public class User extends BaseModel {
    private String name;
    private String email;
    private String passWord;
    @OneToMany(mappedBy = "user")
    private List<UserAddress> userAddress;
    @ManyToMany( fetch = FetchType.EAGER)
    private List<Roles> role;
}
