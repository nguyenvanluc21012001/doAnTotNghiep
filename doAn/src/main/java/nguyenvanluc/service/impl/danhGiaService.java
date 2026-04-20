package nguyenvanluc.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nguyenvanluc.converter.danhGiaConverter;
import nguyenvanluc.dto.danhGiaDTO;
import nguyenvanluc.dto.danhGiaId;
import nguyenvanluc.entity.danhGiaEntity;
import nguyenvanluc.repository.danhGiaRepository;
import nguyenvanluc.service.IDanhGiaService;

@Service
public class danhGiaService implements IDanhGiaService {
	@Autowired
	private danhGiaRepository danhGiaRepository;
	@Autowired
	private danhGiaConverter danhGiaConverter;
	
    // hiển thị đánh gíá cho từng sản phẩm
	@Override
	public List<danhGiaDTO> getById(int sanPhamId) {
		List<danhGiaEntity> danhGiaEntity = danhGiaRepository.findBySanPham_IdAndTonTai(sanPhamId, 1);
		return danhGiaConverter.toDTOList(danhGiaEntity);
	}

	// hiển thị tất cả đánh giá trong quản ly đánh giá
	@Override
	public List<danhGiaDTO> getAll() {
		List<danhGiaEntity> danhGiaEntity = danhGiaRepository.findByTonTai(1);
		return danhGiaConverter.toDTOList(danhGiaEntity);
	}

	//xóa đánh giá
	@Override
	public void delete(danhGiaId danhGiaId) {
		danhGiaEntity danhGiaEntity = danhGiaRepository.findByUser_IdAndSanPham_Id(danhGiaId.getUser(), danhGiaId.getSanPham());
		System.out.println("User: " + danhGiaId.getUser());
		System.out.println("SP: " + danhGiaId.getSanPham());
		if(danhGiaEntity!=null) {
			danhGiaEntity.setTonTai(0);
			danhGiaRepository.save(danhGiaEntity);
		}
	}

	//lưu đánh giá
	@Override
	public danhGiaDTO save(danhGiaDTO danhGiaDTO) {
		danhGiaEntity danhGiaEntity =  danhGiaConverter.toEntity(danhGiaDTO);
		danhGiaEntity = danhGiaRepository.save(danhGiaEntity);
		return danhGiaConverter.toDTO(danhGiaEntity);
	}

}
