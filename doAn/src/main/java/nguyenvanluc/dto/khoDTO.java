package nguyenvanluc.dto;

public class khoDTO {
	private Integer sanPhamId;
	private Integer sizeId;
	private Integer soLuong;

	public khoDTO() {

	}

	public khoDTO(Integer sanPhamId, Integer sizeId, Integer soLuong) {
		this.sanPhamId = sanPhamId;
		this.sizeId = sizeId;
		this.soLuong = soLuong;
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

	
//toi nghi nen bo cuaHang_id ra khoi san pham vaf them danhMucCuaHang vaof they cho danhMuc_id
}
