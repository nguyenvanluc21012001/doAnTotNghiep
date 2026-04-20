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
@Table(name = "anh")
@Data

public class anhEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "hinhAnh")
    private String hinhAnh;
    
    @OneToMany(mappedBy = "anh")
    private List<sanPhamEntity> sanPham;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getHinhAnh() {
		return hinhAnh;
	}

	public void setHinhAnh(String hinhAnh) {
		this.hinhAnh = hinhAnh;
	}

	public List<sanPhamEntity> getSanPham() {
		return sanPham;
	}

	public void setSanPham(List<sanPhamEntity> sanPham) {
		this.sanPham = sanPham;
	}
    
    
}
