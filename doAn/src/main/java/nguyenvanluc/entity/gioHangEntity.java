package nguyenvanluc.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import lombok.Data;
import nguyenvanluc.dto.gioHangId;

@Entity
@Table(name = "gioHang")
@IdClass(gioHangId.class)
@Data

public class gioHangEntity {

	@Id
	@ManyToOne
	@JoinColumn(name = "user_id")
	private userEntity user;

	@Id
	@ManyToOne
	@JoinColumn(name = "sanPham_id")
	private sanPhamEntity sanPham;

	@Id
	@ManyToOne
	@JoinColumn(name = "size_id")
	private sizeEntity size;

	@Column(name = "soLuong")
	private Integer soLuong;

	public userEntity getUser() {
		return user;
	}

	public void setUser(userEntity user) {
		this.user = user;
	}

	public sanPhamEntity getSanPham() {
		return sanPham;
	}

	public void setSanPham(sanPhamEntity sanPham) {
		this.sanPham = sanPham;
	}

	public sizeEntity getSize() {
		return size;
	}

	public void setSize(sizeEntity size) {
		this.size = size;
	}

	public Integer getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(Integer soLuong) {
		this.soLuong = soLuong;
	}
	
	
}