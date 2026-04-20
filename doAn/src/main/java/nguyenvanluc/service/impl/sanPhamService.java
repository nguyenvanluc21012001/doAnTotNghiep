package nguyenvanluc.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nguyenvanluc.converter.sanPhamConverter;
import nguyenvanluc.dto.sanPhamDTO;
import nguyenvanluc.dto.themSanPhamDTO;
import nguyenvanluc.entity.sanPhamEntity;
import nguyenvanluc.repository.sanPhamRepository;
import nguyenvanluc.service.ISanPhamService;

@Service
public class sanPhamService implements ISanPhamService{
	@Autowired
    private sanPhamRepository sanPhamRepository;
	@Autowired
    private sanPhamConverter sanPhamConverter;
    
	@Override
	public List<sanPhamDTO> getAll() {
		List<sanPhamEntity> sanPhamEntity = sanPhamRepository.findByTonTai(1);
		return sanPhamConverter.toDTOList(sanPhamEntity);
	}

	@Override
	public sanPhamDTO getById(int sanPhamId) {
		sanPhamEntity sanPhamEntity = sanPhamRepository
	            .findById(sanPhamId)
	            .orElseThrow(() ->
	                new RuntimeException("Không tìm thấy sản phẩm"));
		return sanPhamConverter.toDTO(sanPhamEntity);
	}

	@Override
	public sanPhamDTO update(int id,themSanPhamDTO themSanPhamDTO) {
		sanPhamEntity sanPhamEntity = sanPhamRepository.findById(id).orElse(null);
	    // cập nhật dữ liệu
		sanPhamConverter.toEntity1(themSanPhamDTO, sanPhamEntity);
	    sanPhamRepository.save(sanPhamEntity);
		return sanPhamConverter.toDTO(sanPhamEntity);
	}

	@Override
	public sanPhamDTO save(themSanPhamDTO themSanPhamDTO) {
		sanPhamEntity sanPhamEntity =  sanPhamConverter.toEntity1(themSanPhamDTO);
		sanPhamEntity.setTonTai(1);
		sanPhamEntity = sanPhamRepository.save(sanPhamEntity);
		return sanPhamConverter.toDTO(sanPhamEntity);
	}

	@Override
	public List<sanPhamDTO> getByTieuDe(String tieuDe) {
		 if (tieuDe == null || tieuDe.trim().isEmpty()) {
		        return sanPhamConverter.toDTOList(
		            sanPhamRepository.findByTonTai(1)
		        );
		    }

		    List<sanPhamEntity> entities =
		        sanPhamRepository
		        .findByTonTaiAndTieuDeContaining(1, tieuDe.trim());

		    return sanPhamConverter.toDTOList(entities);
	}

	@Override
	public List<sanPhamDTO> getByDanhMucId(int danhMucId) {
		List<sanPhamEntity> sanPhamEntity = sanPhamRepository.findByTonTaiAndDanhMuc_Id(1, danhMucId);
		return sanPhamConverter.toDTOList(sanPhamEntity);
	}

	@Override
	public void xoa(int id) {
		sanPhamEntity sanPhamEntity = sanPhamRepository.findById(id).orElse(null);
		sanPhamEntity.setTonTai(0);
		sanPhamRepository.save(sanPhamEntity);
		
	}
	
	

}
