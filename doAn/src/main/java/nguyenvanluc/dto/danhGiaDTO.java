package nguyenvanluc.dto;

public class danhGiaDTO {
	private Integer userId;
	private Integer sanPhamId;
	private String noiDung;
	private Integer tonTai;

	public danhGiaDTO() {

	}

	public danhGiaDTO(Integer userId, Integer sanPhamId, String noiDung, Integer tonTai) {
		this.userId = userId;
		this.sanPhamId = sanPhamId;
		this.noiDung = noiDung;
		this.tonTai = tonTai;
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
