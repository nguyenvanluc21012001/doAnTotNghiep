package nguyenvanluc.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import lombok.Data;
import nguyenvanluc.dto.chiTietDonHangId;

@Entity
@Table(name = "chiTietdonHang")
@IdClass(chiTietDonHangId.class)
@Data

public class chiTietDonHangEntity {

    @Id
    @ManyToOne
    @JoinColumn(name = "donHang_id")
    private donHangEntity donHang;

    @Id
    @ManyToOne
    @JoinColumn(name = "sanPham_id")
    private sanPhamEntity sanPham;

    @Id
    @ManyToOne
    @JoinColumn(name = "size_id")
    private sizeEntity size;

    @Column(name = "giaLucMua")
    private Integer giaLucMua;
    
    @Column(name = "soLuong")
    private Integer soLuong;

	public donHangEntity getDonHang() {
		return donHang;
	}

	public void setDonHang(donHangEntity donHang) {
		this.donHang = donHang;
	}

	public sanPhamEntity getSanPham() {
		return sanPham;
	}

	public void setSanPham(sanPhamEntity sanPham) {
		this.sanPham = sanPham;
	}

	public sizeEntity getSize() {
		return size;
	}

	public void setSize(sizeEntity size) {
		this.size = size;
	}

	public Integer getGiaLucMua() {
		return giaLucMua;
	}

	public void setGiaLucMua(Integer giaLucMua) {
		this.giaLucMua = giaLucMua;
	}

	public Integer getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(Integer soLuong) {
		this.soLuong = soLuong;
	}
    
    
}
