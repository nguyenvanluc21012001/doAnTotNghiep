package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import nguyenvanluc.dto.roleDTO;
import nguyenvanluc.entity.roleEntity;


@Component
public class roleConverter {
	
	public roleEntity toEntity(roleDTO dto) {
		roleEntity entity = new roleEntity();
		entity.setId(dto.getRole_id());
		entity.setTen(dto.getTen());
		return entity;
	}
	
	public roleDTO toDTO(roleEntity entity) {
		roleDTO dto = new roleDTO();
		if (entity.getId()!=0) {
			dto.setRole_id(entity.getId());
		}
		dto.setTen(entity.getTen());
		return dto;
	}
	
	public roleEntity toEntity(roleDTO dto, roleEntity entity) {
		entity.setId(dto.getRole_id());
		entity.setTen(dto.getTen());
		return entity;
	}
	public List<roleDTO> toDTOList(List<roleEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
