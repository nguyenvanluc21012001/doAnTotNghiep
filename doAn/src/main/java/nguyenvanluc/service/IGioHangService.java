package nguyenvanluc.service;

import java.util.List;

import nguyenvanluc.dto.gioHangDTO;



public interface IGioHangService {
	List<gioHangDTO> getById(int userId);
	gioHangDTO save(gioHangDTO gioHangDTO);
	void xoaSanPhamKhoiGioHang(gioHangDTO gioHangDTO);
}
