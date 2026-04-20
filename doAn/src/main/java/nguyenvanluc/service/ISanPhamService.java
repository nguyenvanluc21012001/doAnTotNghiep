package nguyenvanluc.service;

import java.util.List;

import nguyenvanluc.dto.sanPhamDTO;
import nguyenvanluc.dto.themSanPhamDTO;

public interface ISanPhamService {
	List<sanPhamDTO> getAll();
	sanPhamDTO getById(int sanPhamId);
	sanPhamDTO update(int id,themSanPhamDTO themSanPhamDTO);
	sanPhamDTO save(themSanPhamDTO themSanPhamDTO);
	void xoa(int id);
	List<sanPhamDTO> getByTieuDe(String tieuDe);
	List<sanPhamDTO> getByDanhMucId(int danhMucId);
}
