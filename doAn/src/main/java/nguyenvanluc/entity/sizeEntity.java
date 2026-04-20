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
@Table(name = "size")
@Data

public class sizeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "ten")
    private String ten;
    
    @OneToMany(mappedBy = "size")
    private List<khoEntity> khos;
    
    @OneToMany(mappedBy = "size")
    private List<gioHangEntity> gioHangs;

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

	public List<khoEntity> getKhos() {
		return khos;
	}

	public void setKhos(List<khoEntity> khos) {
		this.khos = khos;
	}

	public List<gioHangEntity> getGioHangs() {
		return gioHangs;
	}

	public void setGioHangs(List<gioHangEntity> gioHangs) {
		this.gioHangs = gioHangs;
	}
    
    
}