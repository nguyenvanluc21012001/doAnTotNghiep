package nguyenvanluc.dto;

import java.io.Serializable;

import lombok.Data;
@Data
public class gioHangId implements Serializable {
	private Integer user;
	private Integer sanPham;
	private Integer size;

	public gioHangId() {

	}

	public gioHangId(Integer user, Integer sanPham, Integer size) {
		this.user = user;
		this.sanPham = sanPham;
		this.size = size;
	}

	public Integer getUser() {
		return user;
	}

	public void setUser(Integer user) {
		this.user = user;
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