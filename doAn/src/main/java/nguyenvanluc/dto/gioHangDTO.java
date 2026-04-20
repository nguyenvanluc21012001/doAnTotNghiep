package nguyenvanluc.dto;

public class gioHangDTO {
	private Integer userId;
	private Integer sanPhamId;
	private Integer sizeId;
	private Integer soLuong;

	public gioHangDTO() {

	}

	public gioHangDTO(Integer userId, Integer sanPhamId, Integer sizeId, Integer soLuong) {
		this.userId = userId;
		this.sanPhamId = sanPhamId;
		this.sizeId = sizeId;
		this.soLuong = soLuong;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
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

	public Integer getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(Integer soLuong) {
		this.soLuong = soLuong;
	}

	

}
