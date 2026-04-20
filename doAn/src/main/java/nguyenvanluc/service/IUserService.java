package nguyenvanluc.service;

import java.util.List;

import nguyenvanluc.dto.dangNhapDTO;
import nguyenvanluc.dto.userDTO;

public interface IUserService {
	userDTO getByTaiKhoanMatKhau(dangNhapDTO dangNhapDTO);
	userDTO getById(int userId);
	userDTO save(dangNhapDTO dangNhapDTO);
	List<userDTO> getAll();
	void khoa(int id);
	void moKhoa(int id);
}
