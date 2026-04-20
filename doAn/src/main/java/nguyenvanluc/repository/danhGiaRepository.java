package nguyenvanluc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import nguyenvanluc.dto.danhGiaId;
import nguyenvanluc.entity.danhGiaEntity;

public interface danhGiaRepository extends JpaRepository<danhGiaEntity,danhGiaId>{
	List<danhGiaEntity> findBySanPham_IdAndTonTai(Integer sanPhamId, Integer tonTai);
	List<danhGiaEntity> findByTonTai(Integer tonTai);
	danhGiaEntity findByUser_IdAndSanPham_Id(Integer userId, Integer sanPhamId);
}
