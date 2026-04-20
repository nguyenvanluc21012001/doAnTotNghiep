package nguyenvanluc.dto;

public class roleDTO {
	private Integer role_id;
	private String ten;

	public roleDTO() {
	}

	public roleDTO(Integer role_id, String ten) {
		this.role_id = role_id;
		this.ten = ten;
	}

	public Integer getRole_id() {
		return role_id;
	}

	public void setRole_id(Integer role_id) {
		this.role_id = role_id;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	

}
