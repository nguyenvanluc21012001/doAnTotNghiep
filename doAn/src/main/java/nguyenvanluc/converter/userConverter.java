package nguyenvanluc.converter;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import nguyenvanluc.dto.userDTO;
import nguyenvanluc.entity.roleEntity;
import nguyenvanluc.entity.userEntity;
import nguyenvanluc.repository.roleRepository;

@Component
public class userConverter {

    @Autowired
    private roleRepository roleRepository;

    
    // CREATE
    public userEntity toEntity(userDTO dto) {
        userEntity entity = new userEntity();
        entity.setTenDangNhap(dto.getTenDangNhap());
        entity.setTonTai(dto.getTonTai());

        if (dto.getRoleId() != null) {
            roleEntity role =
                    roleRepository.findById(dto.getRoleId()).orElse(null);
            entity.setRole(role);
        }

        return entity;
    }

    // UPDATE
    public userEntity toEntity(userDTO dto, userEntity entity) {

        entity.setTenDangNhap(dto.getTenDangNhap());
        entity.setTonTai(dto.getTonTai());

        if (dto.getRoleId() != null) {
            roleEntity role =
                    roleRepository.findById(dto.getRoleId()).orElse(null);
            entity.setRole(role);
        }

        return entity;
    }

    // ENTITY → DTO
    public userDTO toDTO(userEntity entity) {

        userDTO dto = new userDTO();

        dto.setUser_id(entity.getId());
        dto.setTenDangNhap(entity.getTenDangNhap());
        dto.setTonTai(entity.getTonTai());

        if (entity.getRole() != null) {
            dto.setRoleId(entity.getRole().getId());
        }

        return dto;
    }
    
    public List<userDTO> toDTOList(List<userEntity> entities){
    	return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
}