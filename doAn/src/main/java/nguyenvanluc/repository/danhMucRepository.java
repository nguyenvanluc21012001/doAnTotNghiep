package nguyenvanluc.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import nguyenvanluc.entity.danhMucEntity;

public interface danhMucRepository extends JpaRepository<danhMucEntity,Integer>{
	List<danhMucEntity> findByTonTai(Integer tonTai);
	Optional<danhMucEntity> findByTenAndTonTai(String ten, Integer tonTai);
}
