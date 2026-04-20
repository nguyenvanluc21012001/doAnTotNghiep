package nguyenvanluc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import nguyenvanluc.entity.sanPhamEntity;

public interface sanPhamRepository extends JpaRepository<sanPhamEntity,Integer> {
	List<sanPhamEntity> findByTonTaiAndDanhMuc_Id(Integer tonTai, Integer danhMuc_id);
	List<sanPhamEntity> findByTonTaiAndTieuDeContaining(Integer tonTai, String tieuDe);
	List<sanPhamEntity> findByTonTai(Integer tonTai);
}
