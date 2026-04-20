package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import nguyenvanluc.dto.donHangDTO;
import nguyenvanluc.entity.donHangEntity;
import nguyenvanluc.entity.maGiamGiaEntity;
import nguyenvanluc.entity.trangThaiDonHangEntity;
import nguyenvanluc.entity.userEntity;
import nguyenvanluc.repository.maGiamGiaRepository;
import nguyenvanluc.repository.trangThaiDonHangRepository;
import nguyenvanluc.repository.userRepository;


@Component
public class donHangConverter {
	@Autowired
	private userRepository userRepository;
	@Autowired
	private maGiamGiaRepository maGiamGiaRepository;
	@Autowired
	private trangThaiDonHangRepository trangThaiDonHangRepository;

	public donHangEntity toEntity(donHangDTO dto) {
		donHangEntity entity = new donHangEntity();
		//entity.setDonHangId(dto.getId());
		entity.setTen(dto.getTen());
		entity.setSoDienThoai(dto.getSdt());
		entity.setDiaChi(dto.getDiaChiNhan());
		entity.setTongTienSauCung(dto.getTongTienSauCung());
		entity.setThoiGianDat(dto.getThoiGianDat());
		entity.setTonTai(dto.getTonTai());
		userEntity userEntity = userRepository.findById(dto.getUserId()).orElse(null);
		entity.setUser(userEntity);
		maGiamGiaEntity maGiamGiaEntity = maGiamGiaRepository.findById(dto.getMaGiamGiaId()).orElse(null);
		entity.setMaGiamGia(maGiamGiaEntity);
		trangThaiDonHangEntity trangThaiDonHangEntity = trangThaiDonHangRepository.findById(dto.getTrangThaiDonHangId()).orElse(null);
		entity.setTrangThaiDonHang(trangThaiDonHangEntity);
		return entity;
	}
	
	public donHangDTO toDTO(donHangEntity entity) {
		donHangDTO dto = new donHangDTO();
		if (entity.getDonHangId()!=0) {
			dto.setId(entity.getDonHangId());
		}
		dto.setTen(entity.getTen());
		dto.setSdt(entity.getSoDienThoai());
		dto.setDiaChiNhan(entity.getDiaChi());
		dto.setTongTienSauCung(entity.getTongTienSauCung());
		dto.setThoiGianDat(entity.getThoiGianDat());
		dto.setTonTai(entity.getTonTai());
		dto.setUserId(entity.getUser().getId());
		dto.setMaGiamGiaId(entity.getMaGiamGia().getId());
		dto.setTrangThaiDonHangId(entity.getTrangThaiDonHang().getId());
		return dto;
	}
	
	public donHangEntity toEntity(donHangDTO dto, donHangEntity entity) {
		entity.setDonHangId(dto.getId());
		entity.setTen(dto.getTen());
		entity.setSoDienThoai(dto.getSdt());
		entity.setDiaChi(dto.getDiaChiNhan());
		entity.setTongTienSauCung(dto.getTongTienSauCung());
		entity.setThoiGianDat(dto.getThoiGianDat());
		entity.setTonTai(dto.getTonTai());
		userEntity userEntity = userRepository.findById(dto.getUserId()).orElse(null);
		entity.setUser(userEntity);
		maGiamGiaEntity maGiamGiaEntity = maGiamGiaRepository.findById(dto.getMaGiamGiaId()).orElse(null);
		entity.setMaGiamGia(maGiamGiaEntity);
		trangThaiDonHangEntity trangThaiDonHangEntity = trangThaiDonHangRepository.findById(dto.getTrangThaiDonHangId()).orElse(null);
		entity.setTrangThaiDonHang(trangThaiDonHangEntity);
		return entity;
	}
	public List<donHangDTO> toDTOList(List<donHangEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
