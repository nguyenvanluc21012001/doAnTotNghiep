package nguyenvanluc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import nguyenvanluc.entity.maGiamGiaEntity;

public interface maGiamGiaRepository extends JpaRepository<maGiamGiaEntity,Integer>{
	 maGiamGiaEntity findByNgayTrongThang(Integer ngay);
}
