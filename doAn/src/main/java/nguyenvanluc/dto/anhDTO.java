package nguyenvanluc.dto;

public class anhDTO {
	private Integer id;
	private String hinhAnh;

	public anhDTO() {

	}

	public anhDTO(Integer id, String hinhAnh) {
		this.id = id;
		this.hinhAnh = hinhAnh;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getHinhAnh() {
		return hinhAnh;
	}

	public void setHinhAnh(String hinhAnh) {
		this.hinhAnh = hinhAnh;
	}

}
