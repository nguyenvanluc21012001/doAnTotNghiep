package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import nguyenvanluc.dto.gioHangDTO;
import nguyenvanluc.entity.gioHangEntity;
import nguyenvanluc.entity.sanPhamEntity;
import nguyenvanluc.entity.sizeEntity;
import nguyenvanluc.entity.userEntity;
import nguyenvanluc.repository.sanPhamRepository;
import nguyenvanluc.repository.sizeRepository;
import nguyenvanluc.repository.userRepository;


@Component
public class gioHangConverter {
	@Autowired
	private userRepository userRepository;
	@Autowired
	private sanPhamRepository sanPhamRepository;
	@Autowired
	private sizeRepository sizeRepository;

	public gioHangEntity toEntity(gioHangDTO dto) {
		gioHangEntity entity = new gioHangEntity();
		entity.setSoLuong(dto.getSoLuong());
		userEntity userEntity = userRepository.findById(dto.getUserId()).orElse(null);
		entity.setUser(userEntity);
		sanPhamEntity sanPhamEntity = sanPhamRepository.findById(dto.getSanPhamId()).orElse(null);
		entity.setSanPham(sanPhamEntity);
		sizeEntity sizeEntity = sizeRepository.findById(dto.getSizeId()).orElse(null);
		entity.setSize(sizeEntity);
		return entity;
	}
	
	public gioHangDTO toDTO(gioHangEntity entity) {
		gioHangDTO dto = new gioHangDTO();
		dto.setSoLuong(entity.getSoLuong());
		dto.setUserId(entity.getUser().getId());
		dto.setSanPhamId(entity.getSanPham().getId());
		dto.setSizeId(entity.getSize().getId());
		return dto;
	}
	
	public gioHangEntity toEntity(gioHangDTO dto, gioHangEntity entity) {
		entity.setSoLuong(dto.getSoLuong());
		userEntity userEntity = userRepository.findById(dto.getUserId()).orElse(null);
		entity.setUser(userEntity);
		sanPhamEntity sanPhamEntity = sanPhamRepository.findById(dto.getSanPhamId()).orElse(null);
		entity.setSanPham(sanPhamEntity);
		sizeEntity sizeEntity = sizeRepository.findById(dto.getSizeId()).orElse(null);
		entity.setSize(sizeEntity);
		return entity;
	}
	public List<gioHangDTO> toDTOList(List<gioHangEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
