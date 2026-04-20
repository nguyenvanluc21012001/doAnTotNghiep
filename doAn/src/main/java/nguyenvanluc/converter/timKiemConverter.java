package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import nguyenvanluc.dto.timKiemDTO;
import nguyenvanluc.entity.timKiemEntity;
import nguyenvanluc.entity.userEntity;
import nguyenvanluc.repository.userRepository;

@Component
public class timKiemConverter {
	@Autowired
	private userRepository userRepository;

	public timKiemEntity toEntity(timKiemDTO dto) {
		timKiemEntity entity = new timKiemEntity();
		//entity.setId(dto.getId());
		entity.setTimKiem(dto.getTimKiem());
		entity.setThoiGianTimKiem(dto.getThoiGianTimKiem());
		userEntity userEntity = userRepository.findById(dto.getUserId()).orElse(null);
		entity.setUser(userEntity);
		return entity;
	}

	public timKiemDTO toDTO(timKiemEntity entity) {
		timKiemDTO dto = new timKiemDTO();
		if (entity.getId() != 0) {
			dto.setId(entity.getId());
		}
		dto.setTimKiem(entity.getTimKiem());
		dto.setThoiGianTimKiem(entity.getThoiGianTimKiem());
		dto.setUserId(entity.getUser().getId());
		return dto;
	}

	public timKiemEntity toEntity(timKiemDTO dto, timKiemEntity entity) {
		entity.setId(dto.getId());
		entity.setTimKiem(dto.getTimKiem());
		entity.setThoiGianTimKiem(dto.getThoiGianTimKiem());
		userEntity userEntity = userRepository.findById(dto.getUserId()).orElse(null);
		entity.setUser(userEntity);
		return entity;
	}

	public List<timKiemDTO> toDTOList(List<timKiemEntity> entities) {
		return entities.stream().map(this::toDTO).collect(Collectors.toList());
	}
}
