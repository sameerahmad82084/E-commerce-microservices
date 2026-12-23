package com.AuthForEcommerce.Authentication.Controller;

import com.AuthForEcommerce.Authentication.DTO.RoleRequestDto;
import com.AuthForEcommerce.Authentication.DTO.RoleResponseDto;
import com.AuthForEcommerce.Authentication.Models.Roles;
import com.AuthForEcommerce.Authentication.Services.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/role")
public class RoleController {
    private RoleService roleService;
    public RoleController(RoleService roleService){
        this.roleService=roleService;
    }
    @PostMapping("/add")
    public ResponseEntity<RoleResponseDto> CreateRole(@RequestBody RoleRequestDto role){
        Roles roles=roleService.AddRole(role.getRoleName());
        RoleResponseDto roleResponseDto=new RoleResponseDto();
        roleResponseDto.setRoleName(roles.getRoleName());
        ResponseEntity<RoleResponseDto> response=new ResponseEntity<>(roleResponseDto,
                HttpStatus.OK);
        return response;
    }
}
