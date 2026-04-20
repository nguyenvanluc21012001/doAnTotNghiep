package nguyenvanluc.dto;

import java.time.LocalDateTime;

public class donHangDTO {
	private Integer id;
	private Integer userId;
	private String ten;
	private String sdt;
	private String diaChiNhan;
	private Integer tongTienSauCung;
	private Integer maGiamGiaId;
	private LocalDateTime thoiGianDat;
	private Integer trangThaiDonHangId;
	private Integer tonTai;

	public donHangDTO() {

	}

	public donHangDTO(Integer id, Integer userId, String ten, String sdt, String diaChiNhan, Integer tongTienSauCung,
			Integer maGiamGiaId, LocalDateTime thoiGianDat, Integer trangThaiDonHangId, Integer tonTai) {
		this.id = id;
		this.userId = userId;
		this.ten = ten;
		this.sdt = sdt;
		this.diaChiNhan = diaChiNhan;
		this.tongTienSauCung = tongTienSauCung;
		this.maGiamGiaId = maGiamGiaId;
		this.thoiGianDat = thoiGianDat;
		this.trangThaiDonHangId = trangThaiDonHangId;
		this.tonTai = tonTai;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	public String getSdt() {
		return sdt;
	}

	public void setSdt(String sdt) {
		this.sdt = sdt;
	}

	public String getDiaChiNhan() {
		return diaChiNhan;
	}

	public void setDiaChiNhan(String diaChiNhan) {
		this.diaChiNhan = diaChiNhan;
	}

	public Integer getTongTienSauCung() {
		return tongTienSauCung;
	}

	public void setTongTienSauCung(Integer tongTienSauCung) {
		this.tongTienSauCung = tongTienSauCung;
	}

	public Integer getMaGiamGiaId() {
		return maGiamGiaId;
	}

	public void setMaGiamGiaId(Integer maGiamGiaId) {
		this.maGiamGiaId = maGiamGiaId;
	}

	public LocalDateTime getThoiGianDat() {
		return thoiGianDat;
	}

	public void setThoiGianDat(LocalDateTime thoiGianDat) {
		this.thoiGianDat = thoiGianDat;
	}

	public Integer getTrangThaiDonHangId() {
		return trangThaiDonHangId;
	}

	public void setTrangThaiDonHangId(Integer trangThaiDonHangId) {
		this.trangThaiDonHangId = trangThaiDonHangId;
	}

	public Integer getTonTai() {
		return tonTai;
	}

	public void setTonTai(Integer tonTai) {
		this.tonTai = tonTai;
	}

	
}
