package nguyenvanluc.service;

import java.util.List;

import nguyenvanluc.dto.danhGiaDTO;
import nguyenvanluc.dto.danhGiaId;



public interface IDanhGiaService {
	List<danhGiaDTO> getById(int sanPhamId);
	List<danhGiaDTO> getAll();
	void delete(danhGiaId danhGiaId);
	danhGiaDTO save(danhGiaDTO danhGiaDTO);
}
