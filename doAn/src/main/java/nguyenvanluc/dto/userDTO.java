package nguyenvanluc.dto;

public class userDTO {
	private Integer user_id;
	private String tenDangNhap;
	private Integer roleId;
	private Integer tonTai;

	

	public userDTO() {

	}

	public userDTO(Integer user_id, String tenDangNhap, Integer roleId, Integer tonTai) {
		this.user_id = user_id;
		this.tenDangNhap = tenDangNhap;
		this.roleId = roleId;
		this.tonTai = tonTai;
	}

	public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}

	public String getTenDangNhap() {
		return tenDangNhap;
	}

	public void setTenDangNhap(String tenDangNhap) {
		this.tenDangNhap = tenDangNhap;
	}

	public Integer getRoleId() {
		return roleId;
	}

	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	public Integer getTonTai() {
		return tonTai;
	}

	public void setTonTai(Integer tonTai) {
		this.tonTai = tonTai;
	}
	@Override
	public String toString() {
		return "userDTO [user_id=" + user_id + ", tenDangNhap=" + tenDangNhap + ", roleId=" + roleId + ", tonTai="
				+ tonTai + "]";
	}
    
}
