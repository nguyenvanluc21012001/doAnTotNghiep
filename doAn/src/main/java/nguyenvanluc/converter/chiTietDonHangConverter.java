package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import nguyenvanluc.dto.chiTietDonHangDTO;
import nguyenvanluc.entity.chiTietDonHangEntity;
import nguyenvanluc.entity.donHangEntity;
import nguyenvanluc.entity.sanPhamEntity;
import nguyenvanluc.entity.sizeEntity;
import nguyenvanluc.repository.donHangRepository;
import nguyenvanluc.repository.sanPhamRepository;
import nguyenvanluc.repository.sizeRepository;


@Component
public class chiTietDonHangConverter {
	@Autowired	
	private sanPhamRepository sanPhamRepository;
	@Autowired
	private sizeRepository sizeRepository;
	@Autowired
	private donHangRepository donHangRepository;
	
	public chiTietDonHangEntity toEntity(chiTietDonHangDTO dto) {
		chiTietDonHangEntity entity = new chiTietDonHangEntity();
		entity.setGiaLucMua(dto.getGiaLucMua());
		entity.setSoLuong(dto.getSoLuong());
		sanPhamEntity sanPhamEntity = sanPhamRepository.findById(dto.getSanPhamId()).orElse(null);
		entity.setSanPham(sanPhamEntity);
		sizeEntity sizeEntity = sizeRepository.findById(dto.getSizeId()).orElse(null);
		entity.setSize(sizeEntity);
		donHangEntity donHangEntity = donHangRepository.findById(dto.getDonHangId()).orElse(null);
		entity.setDonHang(donHangEntity);
		return entity;
	}
	
	public chiTietDonHangDTO toDTO(chiTietDonHangEntity entity) {
		chiTietDonHangDTO dto = new chiTietDonHangDTO();
		dto.setGiaLucMua(entity.getGiaLucMua());
		dto.setSoLuong(entity.getSoLuong());
		dto.setSanPhamId(entity.getSanPham().getId());
		dto.setSizeId(entity.getSize().getId());
		dto.setDonHangId(entity.getDonHang().getDonHangId());
		return dto;
	}
	
	public chiTietDonHangEntity toEntity(chiTietDonHangDTO dto, chiTietDonHangEntity entity) {
		entity.setGiaLucMua(dto.getGiaLucMua());
		entity.setSoLuong(dto.getSoLuong());
		sanPhamEntity sanPhamEntity = sanPhamRepository.findById(dto.getSanPhamId()).orElse(null);
		entity.setSanPham(sanPhamEntity);
		sizeEntity sizeEntity = sizeRepository.findById(dto.getSizeId()).orElse(null);
		entity.setSize(sizeEntity);
		donHangEntity donHangEntity = donHangRepository.findById(dto.getDonHangId()).orElse(null);
		entity.setDonHang(donHangEntity);
		return entity;
	}
	public List<chiTietDonHangDTO> toDTOList(List<chiTietDonHangEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
