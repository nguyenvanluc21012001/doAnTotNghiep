package nguyenvanluc.dto;

public class trangThaiDonHangDTO {
	private Integer id;
	private String tenTrangThai;

	public trangThaiDonHangDTO() {

	}

	public trangThaiDonHangDTO(Integer id, String tenTrangThai) {
		this.id = id;
		this.tenTrangThai = tenTrangThai;
	}

	public int getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTenTrangThai() {
		return tenTrangThai;
	}

	public void setTenTrangThai(String tenTrangThai) {
		this.tenTrangThai = tenTrangThai;
	}

}
