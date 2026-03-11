package com.rp.SecService.SecurityJwt.Services.Permission;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.rp.SecService.SecurityJwt.Consultas.DTO.ListPermiso;
import com.rp.SecService.SecurityJwt.Repository.Permiso.PermisoRepository;

@Service
public class PermissionServicie {
    

  private final PermisoRepository permisoRepository;

    
    public PermissionServicie(PermisoRepository permisoRepository) {
        this.permisoRepository = permisoRepository;
    }


   public List<ListPermiso> listarTodos() {
    return permisoRepository.findAll().stream()
            .map(permiso -> ListPermiso.builder()
                    .name(permiso.getName())
                    .status(permiso.getStatus())
                    .role(permiso.getRol()) 
                    .build())
            .collect(Collectors.toList());
}
}
