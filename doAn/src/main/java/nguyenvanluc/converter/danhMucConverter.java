package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;
import nguyenvanluc.dto.danhMucDTO;
import nguyenvanluc.entity.danhMucEntity;


@Component
public class danhMucConverter {
	public danhMucEntity toEntity(danhMucDTO dto) {
		danhMucEntity entity = new danhMucEntity();
		//entity.setId(dto.getId());
		entity.setTen(dto.getTen());
		entity.setTonTai(dto.getTonTai());
		return entity;
	}
	
	public danhMucDTO toDTO(danhMucEntity entity) {
		danhMucDTO dto = new danhMucDTO();
		if (entity.getId()!=0) {
			dto.setId(entity.getId());
		}
		dto.setTen(entity.getTen());
		dto.setTonTai(entity.getTonTai());
		return dto;
	}
	
	public danhMucEntity toEntity(danhMucDTO dto, danhMucEntity entity) {
		entity.setId(dto.getId());
		entity.setTen(dto.getTen());
		entity.setTonTai(dto.getTonTai());
		return entity;
	}
	public List<danhMucDTO> toDTOList(List<danhMucEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
