package nguyenvanluc.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import nguyenvanluc.converter.danhMucConverter;
import nguyenvanluc.dto.danhMucDTO;
import nguyenvanluc.dto.themDanhMucDTO;
import nguyenvanluc.entity.danhMucEntity;

import nguyenvanluc.repository.danhMucRepository;
import nguyenvanluc.service.IDanhMucService;

@Service
public class danhMucService implements IDanhMucService {
	@Autowired
	private danhMucRepository danhMucRepository;
	@Autowired
	private danhMucConverter danhMucConverter;

	@Override
	public danhMucDTO getById(int danhMucId) {
		danhMucEntity danhMucEntity = danhMucRepository.findById(danhMucId).orElse(null);
		return danhMucConverter.toDTO(danhMucEntity);
	}

	@Override
	public List<danhMucDTO> getAll() {
		List<danhMucEntity> danhMucEntity = danhMucRepository.findByTonTai(1);
		return danhMucConverter.toDTOList(danhMucEntity);
	}

	@Override
	public danhMucDTO update(danhMucDTO danhMucDTO) {
		danhMucEntity danhMuc1Entity = danhMucRepository.findById(danhMucDTO.getId()).orElse(null);
		danhMucEntity danhMucEntity = danhMucConverter.toEntity(danhMucDTO, danhMuc1Entity);
		danhMucEntity = danhMucRepository.save(danhMucEntity);
		return danhMucConverter.toDTO(danhMucEntity);
	}

	@Override
	public danhMucDTO save(themDanhMucDTO themDanhMucDTO) {
		Optional<danhMucEntity> check = danhMucRepository.findByTenAndTonTai(themDanhMucDTO.getTenDanhMuc(),1);
		if(check.isPresent()) {
			return null;
		}
		danhMucEntity danhMucEntity = new danhMucEntity();
		danhMucEntity.setTen(themDanhMucDTO.getTenDanhMuc());
		danhMucEntity.setTonTai(1);
		danhMucEntity = danhMucRepository.save(danhMucEntity);
		return danhMucConverter.toDTO(danhMucEntity);
	}

	@Override
	public void xoa(int id) {
	    danhMucEntity dm = danhMucRepository.findById(id).orElse(null);

	    if (dm == null) {
	        throw new RuntimeException("Danh mục không tồn tại");
	    }

	    dm.setTonTai(0); 
	    danhMucRepository.save(dm);
	}

}
