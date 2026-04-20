package nguyenvanluc.service;

import java.util.List;
import nguyenvanluc.dto.donHangDTO;
import nguyenvanluc.dto.taoDonHangDTO;

public interface IDonHangService {
	List<donHangDTO> getAll();

	donHangDTO save(taoDonHangDTO taoDonHangDTO);

	donHangDTO getById(int donHangId);
	
	List<donHangDTO> getByUserId(int userId);

	donHangDTO update(donHangDTO donHangDTO);
}
