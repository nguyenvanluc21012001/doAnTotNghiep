package nguyenvanluc.entity;

import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "user")
@Data

public class userEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "tenDangNhap")
    private String tenDangNhap;
    
    @Column(name = "matKhau")
    private String matKhau;
     
    @Column(name = "tonTai")
    private Integer tonTai;

    @ManyToOne
    @JoinColumn(name = "role_id")
    // role cùng tên với cái mappedBy bên roleEntity
    private roleEntity role;

    @OneToMany(mappedBy = "user")
    private List<donHangEntity> donHangs;
    
    @OneToMany(mappedBy = "user")
    private List<gioHangEntity> gioHangs;
    
    @OneToMany(mappedBy = "user")
    private List<danhGiaEntity> danhGias;
    
    @OneToMany(mappedBy = "user")
    private List<timKiemEntity> timKiems;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTenDangNhap() {
		return tenDangNhap;
	}

	public void setTenDangNhap(String tenDangNhap) {
		this.tenDangNhap = tenDangNhap;
	}

	public String getMatKhau() {
		return matKhau;
	}

	public void setMatKhau(String matKhau) {
		this.matKhau = matKhau;
	}

	public Integer getTonTai() {
		return tonTai;
	}

	public void setTonTai(Integer tonTai) {
		this.tonTai = tonTai;
	}

	public roleEntity getRole() {
		return role;
	}

	public void setRole(roleEntity role) {
		this.role = role;
	}

	public List<donHangEntity> getDonHangs() {
		return donHangs;
	}

	public void setDonHangs(List<donHangEntity> donHangs) {
		this.donHangs = donHangs;
	}

	public List<gioHangEntity> getGioHangs() {
		return gioHangs;
	}

	public void setGioHangs(List<gioHangEntity> gioHangs) {
		this.gioHangs = gioHangs;
	}

	public List<danhGiaEntity> getDanhGias() {
		return danhGias;
	}

	public void setDanhGias(List<danhGiaEntity> danhGias) {
		this.danhGias = danhGias;
	}
    
    
}
