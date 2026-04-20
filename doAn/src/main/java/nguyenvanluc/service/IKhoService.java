package nguyenvanluc.service;

import java.util.List;
import nguyenvanluc.dto.khoDTO;


public interface IKhoService {
	Integer getById(int sanPhamId,int sizeId);
	List<khoDTO> getAll();
	List<khoDTO> getBySanPham(int id);
	void update(khoDTO khoDTO);
	khoDTO save(khoDTO khoDTO);
}
