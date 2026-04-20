package nguyenvanluc.dto;

public class sizeDTO {
	private Integer size_id;
	private String ten;

	public sizeDTO() {
	}

	public sizeDTO(Integer size_id, String ten) {

		this.size_id = size_id;
		this.ten = ten;
	}

	public Integer getSize_id() {
		return size_id;
	}

	public void setSize_id(Integer size_id) {
		this.size_id = size_id;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

}
