package nguyenvanluc.dto;

public class danhMucDTO {
	private Integer id;
	private String ten;
	private Integer tonTai;

	public danhMucDTO() {

	}

	public danhMucDTO(Integer id, String ten, Integer tonTai) {
		this.id = id;
		this.ten = ten;
		this.tonTai = tonTai;
	}

	public Integer getTonTai() {
		return tonTai;
	}

	public void setTonTai(Integer tonTai) {
		this.tonTai = tonTai;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

}
