package nguyenvanluc.service;

import java.io.IOException;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import nguyenvanluc.dto.anhDTO;

public interface IAnhService {
	anhDTO save(anhDTO anhDTO);
	List<anhDTO> getAll();
	anhDTO getById(int anhId);
	ResponseEntity<Resource> getImage(int id) throws Exception;
	anhDTO save(MultipartFile file) throws IOException;
}
