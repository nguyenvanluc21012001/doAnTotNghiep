package nguyenvanluc.dto;

public class chiTietDonHangDTO {
	private Integer donHangId;
	private Integer sanPhamId;
	private Integer sizeId;
	private Integer giaLucMua;
	private Integer soLuong;

	public chiTietDonHangDTO() {

	}

	public chiTietDonHangDTO(Integer donHangId, Integer sanPhamId, Integer sizeId, Integer giaLucMua, Integer soLuong) {
		this.donHangId = donHangId;
		this.sanPhamId = sanPhamId;
		this.sizeId = sizeId;
		this.giaLucMua = giaLucMua;
		this.soLuong = soLuong;
	}

	public Integer getDonHangId() {
		return donHangId;
	}

	public void setDonHangId(Integer donHangId) {
		this.donHangId = donHangId;
	}

	public Integer getSanPhamId() {
		return sanPhamId;
	}

	public void setSanPhamId(Integer sanPhamId) {
		this.sanPhamId = sanPhamId;
	}

	public Integer getSizeId() {
		return sizeId;
	}

	public void setSizeId(Integer sizeId) {
		this.sizeId = sizeId;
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
