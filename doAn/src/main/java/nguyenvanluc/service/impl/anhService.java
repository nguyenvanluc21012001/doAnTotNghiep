package nguyenvanluc.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import nguyenvanluc.converter.anhConverter;
import nguyenvanluc.dto.anhDTO;
import nguyenvanluc.entity.anhEntity;
import nguyenvanluc.repository.anhRepository;
import nguyenvanluc.service.IAnhService;

@Service
public class anhService implements IAnhService{
    @Autowired
    private anhRepository anhRepository;
    @Autowired
    private anhConverter anhConverter;
	@Override
	public anhDTO save(anhDTO anhDTO) {
		anhEntity anhEntity =  anhConverter.toEntity(anhDTO);
		anhEntity = anhRepository.save(anhEntity);
		return anhConverter.toDTO(anhEntity);
	}

	@Override
	public List<anhDTO> getAll() {
		List<anhEntity> anhEntity = anhRepository.findAll();
		return anhConverter.toDTOList(anhEntity);
	}

	@Override
	public anhDTO getById(int id) {
		anhEntity anhEntity = anhRepository.findById(id).orElse(null);
		return anhConverter.toDTO(anhEntity);
	}

	@Override
	public ResponseEntity<Resource> getImage(int id) throws Exception{
		 anhDTO anhDTO = getById(id);

		    if (anhDTO == null) {
		        return ResponseEntity.notFound().build();
		    }

		    Path path = Paths.get(System.getProperty("user.dir"),
		            "uploads",
		            "product",
		            anhDTO.getHinhAnh());

		    if (!Files.exists(path)) {
		        return ResponseEntity.notFound().build();
		    }

		    Resource resource = new UrlResource(path.toUri());

		    return ResponseEntity.ok()
		            .contentType(MediaType.IMAGE_JPEG)
		            .body(resource);
	}

	@Override
	public anhDTO save(MultipartFile file) throws IOException {
		 // 1. Tạo tên file
	    String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

	    // 2. Đường dẫn
	    Path path = Paths.get(System.getProperty("user.dir"),
	            "uploads",
	            "product",
	            fileName);

	    // 3. Tạo thư mục
	    Files.createDirectories(path.getParent());

	    // 4. Lưu file
	    Files.write(path, file.getBytes());

	    // 5. Lưu DB
	    anhEntity anh = new anhEntity();
	    anh.setHinhAnh(fileName);

	    anhRepository.save(anh);

	    // 6. Convert sang DTO (nếu bạn đang dùng DTO)
	    return anhConverter.toDTO(anh);
	}
	
}
