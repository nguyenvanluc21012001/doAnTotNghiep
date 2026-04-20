package nguyenvanluc.dto;

public class sanPhamDTO {
	private Integer id;
	private Integer danhMucId;
	private String tieuDe;
	private Integer gia;
	private Integer giaBan;
	private Integer anhId;
	private String moTaSanPham;
	private Integer tonTai;

	public sanPhamDTO() {

	}

	public sanPhamDTO(Integer id, Integer danhMucId, String tieuDe, Integer gia, Integer giaBan, Integer anhId,
			String moTaSanPham, Integer tonTai) {
		this.id = id;
		this.danhMucId = danhMucId;
		this.tieuDe = tieuDe;
		this.gia = gia;
		this.giaBan = giaBan;
		this.anhId = anhId;
		this.moTaSanPham = moTaSanPham;
		this.tonTai = tonTai;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getDanhMucId() {
		return danhMucId;
	}

	public void setDanhMucId(Integer danhMucId) {
		this.danhMucId = danhMucId;
	}

	public String getTieuDe() {
		return tieuDe;
	}

	public void setTieuDe(String tieuDe) {
		this.tieuDe = tieuDe;
	}

	public Integer getGia() {
		return gia;
	}

	public void setGia(Integer gia) {
		this.gia = gia;
	}

	public Integer getGiaBan() {
		return giaBan;
	}

	public void setGiaBan(Integer giaBan) {
		this.giaBan = giaBan;
	}

	public Integer getAnhId() {
		return anhId;
	}

	public void setAnhId(Integer anhId) {
		this.anhId = anhId;
	}

	public String getMoTaSanPham() {
		return moTaSanPham;
	}

	public void setMoTaSanPham(String moTaSanPham) {
		this.moTaSanPham = moTaSanPham;
	}

	public Integer getTonTai() {
		return tonTai;
	}

	public void setTonTai(Integer tonTai) {
		this.tonTai = tonTai;
	}

	
}
