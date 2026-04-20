/**
 * 
 */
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
@Table(name = "sanPham")
@Data

public class sanPhamEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "tieuDe")
    private String tieuDe;
    
    @Column(name = "giaBan")
    private Integer giaBan;
    
    @Column(name = "giaGoc")
    private Integer giaGoc;

    @Column(columnDefinition = "LONGTEXT")
    private String moTaSanPham;
    
    @Column(name = "tonTai")
    private Integer tonTai;
    
    @ManyToOne
    @JoinColumn(name = "danhMuc_id")
    private danhMucEntity danhMuc;

    @ManyToOne
    @JoinColumn(name = "hinhAnh_id")
    private anhEntity anh;
    
    
    public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTieuDe() {
		return tieuDe;
	}

	public void setTieuDe(String tieuDe) {
		this.tieuDe = tieuDe;
	}

	public Integer getGiaBan() {
		return giaBan;
	}

	public void setGiaBan(Integer giaBan) {
		this.giaBan = giaBan;
	}

	public Integer getGiaGoc() {
		return giaGoc;
	}

	public void setGiaGoc(Integer giaGoc) {
		this.giaGoc = giaGoc;
	}

	public String getMoTaSanPham() {
		return moTaSanPham;
	}

	public void setMoTaSanPham(String moTaSanPham) {
		this.moTaSanPham = moTaSanPham;
	}

	public Integer getTonTai() {
		return tonTai;
	}

	public void setTonTai(Integer tonTai) {
		this.tonTai = tonTai;
	}

	public danhMucEntity getDanhMuc() {
		return danhMuc;
	}

	public void setDanhMuc(danhMucEntity danhMuc) {
		this.danhMuc = danhMuc;
	}

	public anhEntity getAnh() {
		return anh;
	}

	public void setAnh(anhEntity anh) {
		this.anh = anh;
	}

	public List<danhGiaEntity> getDanhGias() {
		return danhGias;
	}

	public void setDanhGias(List<danhGiaEntity> danhGias) {
		this.danhGias = danhGias;
	}

	public List<gioHangEntity> getGioHangs() {
		return gioHangs;
	}

	public void setGioHangs(List<gioHangEntity> gioHangs) {
		this.gioHangs = gioHangs;
	}

	public List<khoEntity> getKhos() {
		return khos;
	}

	public void setKhos(List<khoEntity> khos) {
		this.khos = khos;
	}

	public List<chiTietDonHangEntity> getChiTietDonHangs() {
		return chiTietDonHangs;
	}

	public void setChiTietDonHangs(List<chiTietDonHangEntity> chiTietDonHangs) {
		this.chiTietDonHangs = chiTietDonHangs;
	}

	@OneToMany(mappedBy = "sanPham")
    private List<danhGiaEntity> danhGias;
    
    @OneToMany(mappedBy = "sanPham")
    private List<gioHangEntity> gioHangs;
    
    @OneToMany(mappedBy = "sanPham")
    private List<khoEntity> khos;
    
    @OneToMany(mappedBy = "sanPham")
    private List<chiTietDonHangEntity> chiTietDonHangs;
}