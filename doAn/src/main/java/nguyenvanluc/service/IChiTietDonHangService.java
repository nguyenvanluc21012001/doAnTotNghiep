package nguyenvanluc.service;

import java.util.List;

import nguyenvanluc.dto.chiTietDonHangDTO;

public interface IChiTietDonHangService {
	chiTietDonHangDTO save(chiTietDonHangDTO chiTietDonHangDTO);
	List<chiTietDonHangDTO> getById(int donHangId);
}
