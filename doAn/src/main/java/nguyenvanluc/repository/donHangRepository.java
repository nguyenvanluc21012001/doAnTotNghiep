package nguyenvanluc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import nguyenvanluc.entity.donHangEntity;

public interface donHangRepository extends JpaRepository<donHangEntity,Integer> {
	 List<donHangEntity> findByUser_id(Integer userId);
}
