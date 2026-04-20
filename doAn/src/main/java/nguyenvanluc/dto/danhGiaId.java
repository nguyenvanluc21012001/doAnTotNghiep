package nguyenvanluc.dto;

import java.io.Serializable;

import lombok.Data;
@Data
public class danhGiaId implements Serializable {
    private Integer user;
    private Integer sanPham;
    
	public danhGiaId() {
		
	}

	public danhGiaId(Integer user, Integer sanPham) {
		this.user = user;
		this.sanPham = sanPham;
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

	
	
	

	
    
	
}