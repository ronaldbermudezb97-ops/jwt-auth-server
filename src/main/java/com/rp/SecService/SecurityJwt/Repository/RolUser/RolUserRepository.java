package com.rp.SecService.SecurityJwt.Repository.RolUser;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rp.SecService.SecurityJwt.Entities.Rol;
import com.rp.SecService.SecurityJwt.Entities.UserRol;

public interface RolUserRepository extends JpaRepository<UserRol, Long>  {
    
}
