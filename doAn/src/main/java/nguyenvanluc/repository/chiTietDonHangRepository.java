package nguyenvanluc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import nguyenvanluc.dto.chiTietDonHangId;
import nguyenvanluc.entity.chiTietDonHangEntity;

public interface chiTietDonHangRepository extends JpaRepository<chiTietDonHangEntity,chiTietDonHangId>{
	List<chiTietDonHangEntity> findByDonHang_DonHangId(Integer id);
}
