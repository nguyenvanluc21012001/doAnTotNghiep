package nguyenvanluc.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nguyenvanluc.converter.donHangConverter;
import nguyenvanluc.dto.donHangDTO;
import nguyenvanluc.dto.nhanSanPhamFontend;
import nguyenvanluc.dto.taoDonHangDTO;
import nguyenvanluc.entity.chiTietDonHangEntity;
import nguyenvanluc.entity.donHangEntity;
import nguyenvanluc.repository.chiTietDonHangRepository;
import nguyenvanluc.repository.donHangRepository;
import nguyenvanluc.repository.sanPhamRepository;
import nguyenvanluc.repository.sizeRepository;
import nguyenvanluc.service.IDonHangService;

@Service
public class donHangService implements IDonHangService {
	@Autowired
	private donHangRepository donHangRepository;
	@Autowired
	private donHangConverter donHangConverter;
    @Autowired 
    private chiTietDonHangRepository chiTietDonHangRepository;
    @Autowired	
	private sanPhamRepository sanPhamRepository;
	@Autowired
	private sizeRepository sizeRepository;
	@Override
	public List<donHangDTO> getAll() {
		List<donHangEntity> donHangEntity = donHangRepository.findAll();
		return donHangConverter.toDTOList(donHangEntity);
	}


	@Override
	public donHangDTO save(taoDonHangDTO taoDonHangDTO) {
		donHangDTO donHang = new donHangDTO();

        donHang.setUserId(taoDonHangDTO.getSanPham().get(0).getUserId());
        donHang.setTen(taoDonHangDTO.getTen());
        donHang.setSdt(taoDonHangDTO.getSdt());
        donHang.setDiaChiNhan(taoDonHangDTO.getDiaChi());
        donHang.setTongTienSauCung(taoDonHangDTO.getTongTien().intValue());
        donHang.setMaGiamGiaId(taoDonHangDTO.getGiamGia());
        donHang.setThoiGianDat(LocalDateTime.now());
        donHang.setTrangThaiDonHangId(1); // ví dụ: 1 = mới
        donHang.setTonTai(1);
        donHangEntity donHangEntity = donHangConverter.toEntity(donHang);
		donHangEntity = donHangRepository.save(donHangEntity);
	

        // 3️⃣ Lưu chi tiết đơn hàng
        for (nhanSanPhamFontend sp : taoDonHangDTO.getSanPham()) {

        	chiTietDonHangEntity ct = new chiTietDonHangEntity();

            ct.setDonHang(donHangEntity); // ✅ KHÔNG dùng findById nữa

            ct.setSanPham(
                sanPhamRepository.findById(sp.getSanPhamId()).orElse(null)
            );

            ct.setSize(
                sizeRepository.findById(sp.getSizeId()).orElse(null)
            );

            ct.setSoLuong(sp.getSoLuong());
            ct.setGiaLucMua(sp.getGiaBan());

            chiTietDonHangRepository.save(ct);
        }
        
		return donHangConverter.toDTO(donHangEntity);
	}

	@Override
	public donHangDTO getById(int donHangId) {
		donHangEntity donHangEntity = donHangRepository.findById(donHangId).orElse(null);
		return donHangConverter.toDTO(donHangEntity);
	}

	@Override
	public List<donHangDTO> getByUserId(int userId) {
		List<donHangEntity> donHangEntity = donHangRepository.findByUser_id(userId);
		return donHangConverter.toDTOList(donHangEntity);
	}

	@Override
	public donHangDTO update(donHangDTO donHangDTO) {
		donHangEntity donHang1Entity = donHangRepository.findById(donHangDTO.getId()).orElse(null);
		donHangEntity donHangEntity = donHangConverter.toEntity(donHangDTO, donHang1Entity);
		donHangEntity = donHangRepository.save(donHangEntity);
		return donHangConverter.toDTO(donHangEntity);
	}

}
