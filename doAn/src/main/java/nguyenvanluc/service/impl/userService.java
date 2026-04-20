package nguyenvanluc.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nguyenvanluc.dto.dangNhapDTO;
import nguyenvanluc.dto.userDTO;
import nguyenvanluc.entity.roleEntity;
import nguyenvanluc.entity.userEntity;
import nguyenvanluc.service.IUserService;

@Service
public class userService implements IUserService {
	@Autowired
	private nguyenvanluc.repository.userRepository userRepository;

	@Autowired
	private nguyenvanluc.converter.userConverter userConverter;
	
	@Autowired
	private nguyenvanluc.repository.roleRepository roleRepository;
	
	@Override
	public userDTO getById(int userId) {
		userEntity userEntity = userRepository.findById(userId).orElse(null);
		return userConverter.toDTO(userEntity);
	}

	@Override
	public userDTO getByTaiKhoanMatKhau(dangNhapDTO dangNhapDTO) {

		// lấy user từ database
		userEntity user = userRepository.findByTenDangNhapAndTonTai(dangNhapDTO.getTenDangNhap(), 1);
		// kiểm tra tồn tại trước
	    if (user == null)
	        return null;
		// so sánh mật khẩu
		if (!user.getMatKhau().equals(dangNhapDTO.getMatKhau()))
			return null;

		return userConverter.toDTO(user);
	}

	@Override
	public userDTO save(dangNhapDTO dangNhapDTO) {
		// ✅ kiểm tra username tồn tại
		Optional<userEntity> check = userRepository.findByTenDangNhap(dangNhapDTO.getTenDangNhap());
		if (check.isPresent()) {
			return null;
		}
		userEntity userEntity = new userEntity();
		userEntity.setTenDangNhap(dangNhapDTO.getTenDangNhap());
		userEntity.setMatKhau(dangNhapDTO.getMatKhau());
		userEntity.setTonTai(1);
		roleEntity role = roleRepository.findById(1).orElse(null);
        userEntity.setRole(role);
		userEntity = userRepository.save(userEntity);
		return userConverter.toDTO(userEntity);
	}

	@Override
	public List<userDTO> getAll() {
		return userConverter.toDTOList(userRepository.findAll());
	}


	@Override
	public void khoa(int id) {
		userEntity userEntity = userRepository.findById(id).orElse(null);
		userEntity.setTonTai(0);
		userRepository.save(userEntity);
		
	}

	@Override
	public void moKhoa(int id) {
		userEntity userEntity = userRepository.findById(id).orElse(null);
		userEntity.setTonTai(1);
		userRepository.save(userEntity);
		
	}
	

}
