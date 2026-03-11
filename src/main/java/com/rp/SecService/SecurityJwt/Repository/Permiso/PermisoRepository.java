package com.rp.SecService.SecurityJwt.Repository.Permiso;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rp.SecService.SecurityJwt.Entities.Permission;
import com.rp.SecService.SecurityJwt.Entities.Rol;

public interface PermisoRepository extends JpaRepository<Permission, Long>   {
    
}
