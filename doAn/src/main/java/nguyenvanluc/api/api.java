package nguyenvanluc.api;

import java.time.LocalDate;
import java.util.List;

import org.springframework.core.io.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import nguyenvanluc.dto.anhDTO;
import nguyenvanluc.dto.dangNhapDTO;
import nguyenvanluc.dto.danhGiaDTO;
import nguyenvanluc.dto.danhGiaId;
import nguyenvanluc.dto.danhMucDTO;
import nguyenvanluc.dto.donHangDTO;
import nguyenvanluc.dto.gioHangDTO;
import nguyenvanluc.dto.khoDTO;
import nguyenvanluc.dto.maGiamGiaDTO;
import nguyenvanluc.dto.sanPhamDTO;
import nguyenvanluc.dto.sizeDTO;
import nguyenvanluc.dto.taoDonHangDTO;
import nguyenvanluc.dto.themDanhMucDTO;
import nguyenvanluc.dto.themSanPhamDTO;
import nguyenvanluc.dto.userDTO;
import nguyenvanluc.service.IAnhService;
import nguyenvanluc.service.IDanhGiaService;
import nguyenvanluc.service.IDanhMucService;
import nguyenvanluc.service.IDonHangService;
import nguyenvanluc.service.IGioHangService;
import nguyenvanluc.service.IKhoService;
import nguyenvanluc.service.IMaGiamGiaService;
import nguyenvanluc.service.ISanPhamService;
import nguyenvanluc.service.ISizeService;
import nguyenvanluc.service.IUserService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class api {
	@Autowired
	private IUserService userService;
	@Autowired
	private IDanhMucService danhMucService;
	@Autowired
	private ISanPhamService sanPhamService;
	@Autowired
	private ISizeService sizeService;
	@Autowired
	private IAnhService anhService;
	@Autowired
	private IKhoService khoService;
	@Autowired
	private IDanhGiaService danhGiaService;
	@Autowired
	private IGioHangService gioHangService;
    @Autowired
    private IMaGiamGiaService maGiamGiaService;
    @Autowired
    private IDonHangService donHangService;
	@PostMapping("/dangKy")
	public ResponseEntity<?> dangKy(@RequestBody dangNhapDTO dangNhapDTO) {
		userDTO user = userService.save(dangNhapDTO);
		if (user == null) {
			return ResponseEntity.badRequest().body("Tên đăng nhập đã tồn tại");
		}
		System.out.println(user);
		return ResponseEntity.ok(user);
		
	}

	@PostMapping("/dangNhap")
	public ResponseEntity<?> login(@RequestBody dangNhapDTO dangNhapDTO) {
		userDTO user = userService.getByTaiKhoanMatKhau(dangNhapDTO);
		
		if (user == null) {
			return ResponseEntity.badRequest().body("Sai tài khoản hoặc mật khẩu");
		}
		System.out.println(user.toString());
		return ResponseEntity.ok(user);
	}
    
	@PostMapping("/danhMuc")
	public ResponseEntity<?> saveDanhMuc(@RequestBody themDanhMucDTO  themDanhMucDTO) {
		danhMucDTO danhMucDTO = danhMucService.save(themDanhMucDTO);
		if (danhMucDTO == null) {
			return ResponseEntity.badRequest().body("Tên danh mục đã tồn tại");
		}
		return ResponseEntity.ok(danhMucDTO);
	}
	
	@GetMapping("/danhMuc")
	public List<danhMucDTO> getAllDanhMuc() {
		return danhMucService.getAll();
	}
    
	@PostMapping("/sanPham")
	public sanPhamDTO saveSanPham(@RequestBody themSanPhamDTO themSanPhamDTO) {
		return sanPhamService.save(themSanPhamDTO);
	}

	@GetMapping("/sanPham")
	public List<sanPhamDTO> getAllSanPham() {
		return sanPhamService.getAll();
	}

	@GetMapping("/sanPham/search")
	public List<sanPhamDTO> search(@RequestParam String keyword) {
		return sanPhamService.getByTieuDe(keyword);
	}

	@GetMapping("/sanPham/danhMuc/{id}")
	public List<sanPhamDTO> getByDanhMuc(@PathVariable Integer id) {
		return sanPhamService.getByDanhMucId(id);
	}

	@GetMapping("/sanPham/{id}")
	public sanPhamDTO findById(@PathVariable Integer id) {
		return sanPhamService.getById(id);
	}
	
	@PutMapping("/sanPham/{id}")
	public ResponseEntity<?> updateSanPham(
	        @PathVariable Integer id,
	        @RequestBody themSanPhamDTO dto) {

	    try {
	        sanPhamDTO updated = sanPhamService.update(id, dto);
	        return ResponseEntity.ok(updated);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(500).body("Cập nhật thất bại!");
	    }
	}
	
	@DeleteMapping("/sanPham/{id}")
	public ResponseEntity<?> xoaSanPham(@PathVariable Integer id){
		sanPhamService.xoa(id);
		return ResponseEntity.ok("Ok");			
	}
	

	@GetMapping("/kho")
	public Integer getSoLuong(@RequestParam Integer sanPhamId, @RequestParam Integer sizeId) {

		return khoService.getById(sanPhamId, sizeId);
	}
	
	@GetMapping("/kho/{id}")
	public List<khoDTO> getBySanPham(@PathVariable Integer id){
		return khoService.getBySanPham(id);
	}
	
	@PutMapping("/kho")
	public ResponseEntity<?> updateKho(@RequestBody khoDTO khoDTO) {
	    khoService.update(khoDTO);
	    return ResponseEntity.ok("OK");
	}

	@PostMapping("/danhGia")
	public danhGiaDTO saveDanhGia(@RequestBody danhGiaDTO danhGiaDTO) {
		return danhGiaService.save(danhGiaDTO);
	}
    
	@GetMapping("/danhGia")
	public List<danhGiaDTO> getAllDanhGia() {
		return danhGiaService.getAll();
	}
	@GetMapping("/danhGia/{sanPhamId}")
	public List<danhGiaDTO> getDanhGia(@PathVariable Integer sanPhamId) {
		return danhGiaService.getById(sanPhamId);
	}
	
	@DeleteMapping("/danhMuc/{id}")
	public ResponseEntity<?> xoaDanhMuc(@PathVariable Integer id) {
	    danhMucService.xoa(id);
	    return ResponseEntity.ok("Ok");
	}
	
	@DeleteMapping("/user/{id}")
	public ResponseEntity<?> khoaUser(@PathVariable Integer id){
		userService.khoa(id);
		return ResponseEntity.ok("Ok");
	}
	
    @PutMapping("/user/{id}")
    public ResponseEntity<?> moKhoaUser(@PathVariable Integer id){
    	userService.moKhoa(id);
    	return ResponseEntity.ok("Ok");
    }
    
    @GetMapping("/user")
	 public List<userDTO> getAllUser(){
		 return userService.getAll();
	 }
    
	@GetMapping("/size")
	public List<sizeDTO> getAllSize() {
		return sizeService.getAll();
	}

	@PostMapping("/gioHang")
	public gioHangDTO themGioHang(@RequestBody gioHangDTO gioHangDTO) {
		return gioHangService.save(gioHangDTO);
	}

	@GetMapping("/gioHang/{userId}")
	public List<gioHangDTO> getGioHang(@PathVariable Integer userId) {
		return gioHangService.getById(userId);
	}
	
	
	@DeleteMapping(value = "/danhGia", consumes = "application/json")
	public ResponseEntity<?> xoaDanhGia(@RequestBody danhGiaId danhGiaId) {
	    danhGiaService.delete(danhGiaId);
	    return ResponseEntity.ok("Ok");
	}

	@DeleteMapping(value="/gioHang", consumes = "application/json")
	public ResponseEntity<?> xoaSanPham(@RequestBody gioHangDTO gioHangDTO) {
		gioHangService.xoaSanPhamKhoiGioHang(gioHangDTO);
		return ResponseEntity.ok("Ok");
	}

	@GetMapping("/anh")
	public anhDTO getImage() {
		return anhService.getById(1);
	}

	@GetMapping("/anh/{id}")
	public ResponseEntity<Resource> getImage(@PathVariable Integer id) throws Exception {
		return anhService.getImage(id);

	}
	
	@PostMapping("/anh")
	public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
	    try {
	        anhDTO result = anhService.save(file);
	        return ResponseEntity.ok(result);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(500).body("Upload lỗi!");
	    }
	}
	
	@GetMapping("/maGiamGiaTheoNgay")
	    public maGiamGiaDTO getMaHomNay() {

	        int ngay = LocalDate.now().getDayOfMonth();

	        return maGiamGiaService.getByNgay(ngay);
	    }
	@PostMapping("/donHang")
	 public ResponseEntity<?> taoDonHang(@RequestBody taoDonHangDTO data) {
	     System.out.println(data);
	     donHangService.save(data);
	     return ResponseEntity.ok("OK");
	 }
	 
	@GetMapping("/donHang")
	public List<donHangDTO> getDonHang(){
		return donHangService.getAll();
	}
	 
	
	 

}
