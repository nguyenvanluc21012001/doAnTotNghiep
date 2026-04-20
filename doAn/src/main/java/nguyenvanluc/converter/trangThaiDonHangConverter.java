package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import nguyenvanluc.dto.trangThaiDonHangDTO;
import nguyenvanluc.entity.trangThaiDonHangEntity;

@Component
public class trangThaiDonHangConverter {
	public trangThaiDonHangEntity toEntity(trangThaiDonHangDTO dto) {
		trangThaiDonHangEntity entity = new trangThaiDonHangEntity();
		//entity.setId(dto.getId());
		entity.setTen(dto.getTenTrangThai());
		return entity;
	}
	
	public trangThaiDonHangDTO toDTO(trangThaiDonHangEntity entity) {
		trangThaiDonHangDTO dto = new trangThaiDonHangDTO();
		if (entity.getId()!=0) {
			dto.setId(entity.getId());
		}
		dto.setTenTrangThai(entity.getTen());
		return dto;
	}
	
	public trangThaiDonHangEntity toEntity(trangThaiDonHangDTO dto, trangThaiDonHangEntity entity) {
		entity.setId(dto.getId());
		entity.setTen(dto.getTenTrangThai());
		return entity;
	}
	
	public List<trangThaiDonHangDTO> toDTOList(List<trangThaiDonHangEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
