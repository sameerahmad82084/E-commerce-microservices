package com.AuthForEcommerce.Authentication.Services;

import com.AuthForEcommerce.Authentication.Models.Roles;
import com.AuthForEcommerce.Authentication.Repositories.RoleRepository;
import org.springframework.stereotype.Service;



@Service
public class RoleService {
    private RoleRepository roleRepository;
    public RoleService(RoleRepository roleRepository){
        this.roleRepository=roleRepository;
    }
    public Roles AddRole(String name){
        Roles role=new Roles();
        role.setRoleName(name);
       return roleRepository.save(role);

    }
}
