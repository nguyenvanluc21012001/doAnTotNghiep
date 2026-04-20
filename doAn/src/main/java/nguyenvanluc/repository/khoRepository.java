package nguyenvanluc.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import nguyenvanluc.dto.khoId;
import nguyenvanluc.entity.khoEntity;

public interface khoRepository extends JpaRepository<khoEntity,khoId>{
	khoEntity findBySanPham_IdAndSize_Id(Integer sanPhamId,Integer sizeId);
	List<khoEntity> findBySanPham_Id(Integer sanPhamId);
}
