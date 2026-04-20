package nguyenvanluc.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import nguyenvanluc.entity.userEntity;

public interface userRepository extends JpaRepository<userEntity,Integer>{
	 userEntity findByTenDangNhapAndTonTai(String tenDangNhap, Integer tonTai);
	 Optional<userEntity> findByTenDangNhap(String tenDangNhap);
}
