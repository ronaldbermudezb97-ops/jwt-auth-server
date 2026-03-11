package com.rp.SecService.SecurityJwt.Services.Rol;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.rp.SecService.SecurityJwt.Consultas.DTO.ListRol;
import com.rp.SecService.SecurityJwt.Consultas.DTO.ListUser;
import com.rp.SecService.SecurityJwt.Repository.Rol.RolRespository;
import com.rp.SecService.SecurityJwt.Repository.User.UserRepository;
@Service
public class RolService {



  private final RolRespository rolRepository;

    
    public RolService(RolRespository _rolRepository) {
        this.rolRepository = _rolRepository;
    }


     public List<ListRol> listarTodos() {
    return rolRepository.findAll().stream()
            .map(rol -> ListRol.builder()
             
                    .idRol(rol.getIdRol())
                    .name(rol.getName())
                    .build())
            .collect(Collectors.toList());
}
    
}
