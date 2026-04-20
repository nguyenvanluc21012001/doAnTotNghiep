package nguyenvanluc.dto;

import java.io.Serializable;

import lombok.Data;
@Data
public class chiTietDonHangId implements Serializable {
	private Integer donHang;
	private Integer sanPham;
	private Integer size;

	public chiTietDonHangId() {

	}

	public chiTietDonHangId(Integer donHang, Integer sanPham, Integer size) {
		this.donHang = donHang;
		this.sanPham = sanPham;
		this.size = size;
	}

	public Integer getDonHang() {
		return donHang;
	}

	public void setDonHang(Integer donHang) {
		this.donHang = donHang;
	}

	public Integer getSanPham() {
		return sanPham;
	}

	public void setSanPham(Integer sanPham) {
		this.sanPham = sanPham;
	}

	public Integer getSize() {
		return size;
	}

	public void setSize(Integer size) {
		this.size = size;
	}

}
