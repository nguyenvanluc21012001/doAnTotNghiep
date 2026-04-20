package nguyenvanluc.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import nguyenvanluc.converter.gioHangConverter;
import nguyenvanluc.dto.gioHangDTO;
import nguyenvanluc.entity.gioHangEntity;
import nguyenvanluc.repository.giohangRepository;
import nguyenvanluc.service.IGioHangService;

@Service
public class gioHangService implements IGioHangService {
	@Autowired
    private giohangRepository gioHangRepository;
	@Autowired
    private gioHangConverter gioHangConverter;
	@Override
	public List<gioHangDTO> getById(int userId) {
		List<gioHangEntity> gioHangEntity = gioHangRepository.findByUser_id(userId);
		return gioHangConverter.toDTOList(gioHangEntity);
	}

	@Override
	public gioHangDTO save(gioHangDTO gioHangDTO) {
		gioHangEntity gioHangEntity = gioHangConverter.toEntity(gioHangDTO);
		gioHangEntity = gioHangRepository.save(gioHangEntity);
		return gioHangConverter.toDTO(gioHangEntity);
	}
	
	@Override
	@Transactional
	public void xoaSanPhamKhoiGioHang(gioHangDTO gioHangDTO) {
		 gioHangRepository.deleteByUser_IdAndSanPham_IdAndSize_Id(
		            gioHangDTO.getUserId(),
		            gioHangDTO.getSanPhamId(),
		            gioHangDTO.getSizeId()
		    );
    }

}
