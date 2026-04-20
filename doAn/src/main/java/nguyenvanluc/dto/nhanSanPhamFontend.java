package nguyenvanluc.dto;

public class nhanSanPhamFontend {
	private Integer userId;
	private Integer sanPhamId;
	private Integer sizeId;
	private Integer soLuong;
	private String tieuDe;
	private Integer giaBan;
	private Integer anh;
	
	
	public nhanSanPhamFontend() {
		
	}
	public nhanSanPhamFontend(Integer userId, Integer sanPhamId, Integer sizeId, Integer soLuong, String tieuDe,
			Integer giaBan, Integer anh) {
		
		this.userId = userId;
		this.sanPhamId = sanPhamId;
		this.sizeId = sizeId;
		this.soLuong = soLuong;
		this.tieuDe = tieuDe;
		this.giaBan = giaBan;
		this.anh = anh;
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
	public Integer getAnh() {
		return anh;
	}
	public void setAnh(Integer anh) {
		this.anh = anh;
	}
	@Override
	public String toString() {
		return "nhanSanPhamFontend [userId=" + userId + ", sanPhamId=" + sanPhamId + ", sizeId=" + sizeId + ", soLuong="
				+ soLuong + ", tieuDe=" + tieuDe + ", giaBan=" + giaBan + ", anh=" + anh + "]";
	}
	
}
	
	