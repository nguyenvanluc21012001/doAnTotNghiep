package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import nguyenvanluc.dto.maGiamGiaDTO;
import nguyenvanluc.entity.maGiamGiaEntity;

@Component
public class maGiamGiaConverter {
	public maGiamGiaEntity toEntity(maGiamGiaDTO dto) {
		maGiamGiaEntity entity = new maGiamGiaEntity();
		//entity.setId(dto.getId());
		entity.setNgayTrongThang(dto.getNgayTrongThang());
		entity.setPhanTramGiam(dto.getPhanTramGiam());
		return entity;
	}
	
	public maGiamGiaDTO toDTO(maGiamGiaEntity entity) {
		maGiamGiaDTO dto = new maGiamGiaDTO();
		if (entity.getId()!=0) {
			dto.setId(entity.getId());
		}
		dto.setNgayTrongThang(entity.getNgayTrongThang());
		dto.setPhanTramGiam(entity.getPhanTramGiam());
		return dto;
	}
	
	public maGiamGiaEntity toEntity(maGiamGiaDTO dto, maGiamGiaEntity entity) {
		entity.setId(dto.getId());
		entity.setNgayTrongThang(dto.getNgayTrongThang());
		entity.setPhanTramGiam(dto.getPhanTramGiam());
		return entity;
	}
	public List<maGiamGiaDTO> toDTOList(List<maGiamGiaEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
