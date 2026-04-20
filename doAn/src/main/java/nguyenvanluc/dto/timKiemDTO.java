package nguyenvanluc.dto;

import java.time.LocalDateTime;

public class timKiemDTO {
	private Integer id;
	private Integer userId;
	private String timKiem;
	private LocalDateTime thoiGianTimKiem;

	public timKiemDTO() {

	}

	public timKiemDTO(Integer id, Integer userId, String timKiem, LocalDateTime thoiGianTimKiem) {
		this.id = id;
		this.userId = userId;
		this.timKiem = timKiem;
		this.thoiGianTimKiem = thoiGianTimKiem;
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

	

}
