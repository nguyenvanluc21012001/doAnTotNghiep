package nguyenvanluc.entity;

import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "maGiamGia")
@Data

public class maGiamGiaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "ngayTrongThang")
    private Integer ngayTrongThang;
    
    @Column(name = "phanTramGiam")
    private Integer phanTramGiam;
    
	@OneToMany(mappedBy = "maGiamGia")
    private List<donHangEntity> donHangs;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getNgayTrongThang() {
		return ngayTrongThang;
	}

	public void setNgayTrongThang(Integer ngayTrongThang) {
		this.ngayTrongThang = ngayTrongThang;
	}

	public Integer getPhanTramGiam() {
		return phanTramGiam;
	}

	public void setPhanTramGiam(Integer phanTramGiam) {
		this.phanTramGiam = phanTramGiam;
	}

	public List<donHangEntity> getDonHangs() {
		return donHangs;
	}

	public void setDonHangs(List<donHangEntity> donHangs) {
		this.donHangs = donHangs;
	}

}
