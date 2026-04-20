package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import nguyenvanluc.dto.khoDTO;
import nguyenvanluc.entity.khoEntity;
import nguyenvanluc.entity.sanPhamEntity;
import nguyenvanluc.entity.sizeEntity;
import nguyenvanluc.repository.sanPhamRepository;
import nguyenvanluc.repository.sizeRepository;


@Component
public class khoConverter {
	@Autowired	
	private sanPhamRepository sanPhamRepository;
	@Autowired
	private sizeRepository sizeRepository;

	public khoEntity toEntity(khoDTO dto) {
		khoEntity entity = new khoEntity();
		entity.setSoLuongTonKho(dto.getSoLuong());
		sanPhamEntity sanPhamEntity = sanPhamRepository.findById(dto.getSanPhamId()).orElse(null);
		entity.setSanPham(sanPhamEntity);
		sizeEntity sizeEntity = sizeRepository.findById(dto.getSizeId()).orElse(null);
		entity.setSize(sizeEntity);
		return entity;
	}
	
	public khoDTO toDTO(khoEntity entity) {
		khoDTO dto = new khoDTO();
		dto.setSoLuong(entity.getSoLuongTonKho());
		dto.setSanPhamId(entity.getSanPham().getId());
		dto.setSizeId(entity.getSize().getId());
		return dto;
	}
	
	public khoEntity toEntity(khoDTO dto, khoEntity entity) {
		entity.setSoLuongTonKho(dto.getSoLuong());
		sanPhamEntity sanPhamEntity = sanPhamRepository.findById(dto.getSanPhamId()).orElse(null);
		entity.setSanPham(sanPhamEntity);
		sizeEntity sizeEntity = sizeRepository.findById(dto.getSizeId()).orElse(null);
		entity.setSize(sizeEntity);
		return entity;
	}
	public List<khoDTO> toDTOList(List<khoEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
