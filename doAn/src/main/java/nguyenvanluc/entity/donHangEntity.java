package nguyenvanluc.entity;

import java.time.LocalDateTime;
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
@Table(name = "donHang")
@Data

public class donHangEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer donHangId;

    @Column(name = "ten")
    private String ten;
    
    @Column(name = "soDienThoai")
    private String soDienThoai;
    
    @Column(name = "diaChi")
    private String diaChi;
    
    @Column(name = "tongTienSauCung")
    private Integer tongTienSauCung;
    
    @Column(name = "thoiGianDat")
    private LocalDateTime thoiGianDat;
    
    @Column(name = "tonTai")
    private Integer tonTai;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private userEntity user;

    @ManyToOne
    @JoinColumn(name = "maGiamGia_id")
    private maGiamGiaEntity maGiamGia;

    @ManyToOne
    @JoinColumn(name = "trangThai_id")
    private trangThaiDonHangEntity trangThaiDonHang;
    
    @OneToMany(mappedBy = "donHang")
    private List<chiTietDonHangEntity> chiTietDonHangs;
    


	public Integer getDonHangId() {
		return donHangId;
	}

	public void setDonHangId(Integer donHangId) {
		this.donHangId = donHangId;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	public String getSoDienThoai() {
		return soDienThoai;
	}

	public void setSoDienThoai(String soDienThoai) {
		this.soDienThoai = soDienThoai;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

	public Integer getTongTienSauCung() {
		return tongTienSauCung;
	}

	public void setTongTienSauCung(Integer tongTienSauCung) {
		this.tongTienSauCung = tongTienSauCung;
	}

	public LocalDateTime getThoiGianDat() {
		return thoiGianDat;
	}

	public void setThoiGianDat(LocalDateTime thoiGianDat) {
		this.thoiGianDat = thoiGianDat;
	}

	public Integer getTonTai() {
		return tonTai;
	}

	public void setTonTai(Integer tonTai) {
		this.tonTai = tonTai;
	}

	public userEntity getUser() {
		return user;
	}

	public void setUser(userEntity user) {
		this.user = user;
	}

	public maGiamGiaEntity getMaGiamGia() {
		return maGiamGia;
	}

	public void setMaGiamGia(maGiamGiaEntity maGiamGia) {
		this.maGiamGia = maGiamGia;
	}

	public trangThaiDonHangEntity getTrangThaiDonHang() {
		return trangThaiDonHang;
	}

	public void setTrangThaiDonHang(trangThaiDonHangEntity trangThaiDonHang) {
		this.trangThaiDonHang = trangThaiDonHang;
	}

    
}
