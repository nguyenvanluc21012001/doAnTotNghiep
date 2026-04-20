package nguyenvanluc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import nguyenvanluc.dto.gioHangId;
import nguyenvanluc.entity.gioHangEntity;

public interface giohangRepository extends JpaRepository<gioHangEntity,gioHangId>{
	List<gioHangEntity> findByUser_id(Integer id);
    void deleteByUser_IdAndSanPham_IdAndSize_Id(
            Integer userId,
            Integer sanPhamId,
            Integer sizeId
    );
}
