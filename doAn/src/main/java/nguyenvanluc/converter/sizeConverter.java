package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import nguyenvanluc.dto.sizeDTO;
import nguyenvanluc.entity.sizeEntity;


@Component
public class sizeConverter {
	public sizeEntity toEntity(sizeDTO dto) {
		sizeEntity entity = new sizeEntity();
		//entity.setId(dto.getSize_id());
		entity.setTen(dto.getTen());
		return entity;
	}
	
	public sizeDTO toDTO(sizeEntity entity) {
		sizeDTO dto = new sizeDTO();
		if (entity.getId()!=0) {
			dto.setSize_id(entity.getId());
		}
		dto.setTen(entity.getTen());
		return dto;
	}
	
	public sizeEntity toEntity(sizeDTO dto, sizeEntity entity) {
		entity.setId(dto.getSize_id());
		entity.setTen(dto.getTen());
		return entity;
	}
	
	public List<sizeDTO> toDTOList(List<sizeEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
