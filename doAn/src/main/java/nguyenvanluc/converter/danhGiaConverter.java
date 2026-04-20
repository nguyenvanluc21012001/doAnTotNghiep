package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import nguyenvanluc.dto.danhGiaDTO;
import nguyenvanluc.entity.danhGiaEntity;
import nguyenvanluc.entity.sanPhamEntity;
import nguyenvanluc.entity.userEntity;
import nguyenvanluc.repository.sanPhamRepository;
import nguyenvanluc.repository.userRepository;


@Component
public class danhGiaConverter {
	@Autowired
	private userRepository userRepository;
	@Autowired
	private sanPhamRepository sanPhamRepository ;

	public danhGiaEntity toEntity(danhGiaDTO dto) {
		danhGiaEntity entity = new danhGiaEntity();
		entity.setNoiDung(dto.getNoiDung());
		entity.setTonTai(dto.getTonTai());
		userEntity userEntity = userRepository.findById(dto.getUserId()).orElse(null);
		entity.setUser(userEntity);
		sanPhamEntity sanPhamEntity = sanPhamRepository.findById(dto.getSanPhamId()).orElse(null);
		entity.setSanPham(sanPhamEntity);
		return entity;
	}
	
	public danhGiaDTO toDTO(danhGiaEntity entity) {
		danhGiaDTO dto = new danhGiaDTO();
		dto.setNoiDung(entity.getNoiDung());
		dto.setTonTai(entity.getTonTai());
		dto.setUserId(entity.getUser().getId());
		dto.setSanPhamId(entity.getSanPham().getId());
		return dto;
	}
	
	public danhGiaEntity toEntity(danhGiaDTO dto, danhGiaEntity entity) {
		entity.setNoiDung(dto.getNoiDung());
		entity.setTonTai(dto.getTonTai());
		userEntity userEntity = userRepository.findById(dto.getUserId()).orElse(null);
		entity.setUser(userEntity);
		sanPhamEntity sanPhamEntity = sanPhamRepository.findById(dto.getSanPhamId()).orElse(null);
		entity.setSanPham(sanPhamEntity);
		return entity;
	}
	public List<danhGiaDTO> toDTOList(List<danhGiaEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
