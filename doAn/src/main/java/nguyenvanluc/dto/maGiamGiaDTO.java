package nguyenvanluc.dto;

public class maGiamGiaDTO {
	private Integer id;
	private Integer ngayTrongThang;
	private Integer phanTramGiam;

	public maGiamGiaDTO() {

	}

	public maGiamGiaDTO(Integer id, Integer ngayTrongThang, Integer phanTramGiam) {
		this.id = id;
		this.ngayTrongThang = ngayTrongThang;
		this.phanTramGiam = phanTramGiam;
	}

	public int getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public int getNgayTrongThang() {
		return ngayTrongThang;
	}

	public void setNgayTrongThang(Integer ngayTrongThang) {
		this.ngayTrongThang = ngayTrongThang;
	}

	public int getPhanTramGiam() {
		return phanTramGiam;
	}

	public void setPhanTramGiam(Integer phanTramGiam) {
		this.phanTramGiam = phanTramGiam;
	}

}
