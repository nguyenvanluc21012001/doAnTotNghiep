package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import nguyenvanluc.dto.anhDTO;
import nguyenvanluc.entity.anhEntity;

@Component
public class anhConverter {
	public anhEntity toEntity(anhDTO dto) {
		anhEntity entity = new anhEntity();
		//entity.setId(dto.getId());
		entity.setHinhAnh(dto.getHinhAnh());
		return entity;
	}
	
	public anhDTO toDTO(anhEntity entity) {
		anhDTO dto = new anhDTO();
		if (entity.getId()!=0) {
			dto.setId(entity.getId());
		}
		dto.setHinhAnh(entity.getHinhAnh());
		return dto;
	}
	
	public anhEntity toEntity(anhDTO dto, anhEntity entity) {
		entity.setId(dto.getId());
		entity.setHinhAnh(dto.getHinhAnh());
		return entity;
	}
	public List<anhDTO> toDTOList(List<anhEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
