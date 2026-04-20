package nguyenvanluc.dto;

import java.util.List;

public class taoDonHangDTO {
	    private String ten;
	    private String sdt;
	    private String diaChi;
	    private List<nhanSanPhamFontend> sanPham;
	    private Integer giamGia;
	    private Double tongTien;
	    
		public taoDonHangDTO() {
			
		}
		
		public taoDonHangDTO(String ten, String sdt, String diaChi, List<nhanSanPhamFontend> sanPham, Integer giamGia,
				Double tongTien) {
			
			this.ten = ten;
			this.sdt = sdt;
			this.diaChi = diaChi;
			this.sanPham = sanPham;
			this.giamGia = giamGia;
			this.tongTien = tongTien;
		}


		public String getDiaChi() {
			return diaChi;
		}

		public void setDiaChi(String diaChi) {
			this.diaChi = diaChi;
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
		
		public List<nhanSanPhamFontend> getSanPham() {
			return sanPham;
		}
		public void setSanPham(List<nhanSanPhamFontend> sanPham) {
			this.sanPham = sanPham;
		}
		public Integer getGiamGia() {
			return giamGia;
		}
		public void setGiamGia(Integer giamGia) {
			this.giamGia = giamGia;
		}
		public Double getTongTien() {
			return tongTien;
		}
		public void setTongTien(Double tongTien) {
			this.tongTien = tongTien;
		}

		@Override
		public String toString() {
			return "taoDonHangDTO [ten=" + ten + ", sdt=" + sdt + ", diaChi=" + diaChi + ", sanPham=" + sanPham
					+ ", giamGia=" + giamGia + ", tongTien=" + tongTien + "]";
		}

		
}
