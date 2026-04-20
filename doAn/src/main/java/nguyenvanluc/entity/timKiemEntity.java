package nguyenvanluc.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name = "timKiem")
@Data
public class timKiemEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "timKiem")
    private String timKiem;
    
    @Column(name = "thoiGianTimKiem")
    private LocalDateTime thoiGianTimKiem;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private userEntity user;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTimKiem() {
		return timKiem;
	}

	public void setTimKiem(String timKiem) {
		this.timKiem = timKiem;
	}

	public LocalDateTime getThoiGianTimKiem() {
		return thoiGianTimKiem;
	}

	public void setThoiGianTimKiem(LocalDateTime thoiGianTimKiem) {
		this.thoiGianTimKiem = thoiGianTimKiem;
	}

	public userEntity getUser() {
		return user;
	}

	public void setUser(userEntity user) {
		this.user = user;
	}
    
    
}
