package nguyenvanluc.dto;

import java.io.Serializable;

import lombok.Data;
@Data
public class khoId implements Serializable {
	private Integer sanPham;
	private Integer size;

	public khoId() {

	}

	public khoId(Integer sanPham, Integer size) {
		this.sanPham = sanPham;
		this.size = size;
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