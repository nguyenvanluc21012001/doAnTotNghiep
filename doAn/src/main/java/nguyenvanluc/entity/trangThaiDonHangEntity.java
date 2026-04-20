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
@Table(name = "trangThaiDonHang")
@Data

public class trangThaiDonHangEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "ten")
    private String ten;
    
    @OneToMany(mappedBy = "trangThaiDonHang")
    private List<donHangEntity> donHangs;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	public List<donHangEntity> getDonHangs() {
		return donHangs;
	}

	public void setDonHangs(List<donHangEntity> donHangs) {
		this.donHangs = donHangs;
	}
    
    
}
