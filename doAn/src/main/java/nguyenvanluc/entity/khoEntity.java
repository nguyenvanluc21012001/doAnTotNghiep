package nguyenvanluc.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import lombok.Data;
import nguyenvanluc.dto.khoId;

@Entity
@Table(name = "kho")
@IdClass(khoId.class)
@Data

public class khoEntity {

    @Id
    @ManyToOne
    @JoinColumn(name = "sanPham_id")
    private sanPhamEntity sanPham;

    @Id
    @ManyToOne
    @JoinColumn(name = "size_id")
    private sizeEntity size;

    @Column(name = "soLuongTonKho")
    private Integer soLuongTonKho;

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

	public Integer getSoLuongTonKho() {
		return soLuongTonKho;
	}

	public void setSoLuongTonKho(Integer soLuongTonKho) {
		this.soLuongTonKho = soLuongTonKho;
	}
    
}
