package nguyenvanluc.service;

import java.util.List;

import nguyenvanluc.dto.danhMucDTO;
import nguyenvanluc.dto.themDanhMucDTO;


public interface IDanhMucService {
	danhMucDTO getById(int danhMucId);
	List<danhMucDTO> getAll();
	danhMucDTO update(danhMucDTO danhMucDTO);
	danhMucDTO save(themDanhMucDTO themDanhMucDTO);
	void xoa(int danhMucId);
}
