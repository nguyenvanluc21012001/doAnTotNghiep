package nguyenvanluc.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import lombok.Data;
import nguyenvanluc.dto.danhGiaId;

@Entity
@Table(name = "danhGia")
@IdClass(danhGiaId.class)
@Data

public class danhGiaEntity {

    @Id
    @ManyToOne
    @JoinColumn(name = "user_id")
    private userEntity user;

    @Id
    @ManyToOne
    @JoinColumn(name = "sanPham_id")
    private sanPhamEntity sanPham;

    @Column(name = "noiDung")
    private String noiDung;
    
    @Column(name = "tonTai")
    private Integer tonTai;

	public userEntity getUser() {
		return user;
	}

	public void setUser(userEntity user) {
		this.user = user;
	}

	public sanPhamEntity getSanPham() {
		return sanPham;
	}

	public void setSanPham(sanPhamEntity sanPham) {
		this.sanPham = sanPham;
	}

	public String getNoiDung() {
		return noiDung;
	}

	public void setNoiDung(String noiDung) {
		this.noiDung = noiDung;
	}

	public Integer getTonTai() {
		return tonTai;
	}

	public void setTonTai(Integer tonTai) {
		this.tonTai = tonTai;
	}
    
    
}
