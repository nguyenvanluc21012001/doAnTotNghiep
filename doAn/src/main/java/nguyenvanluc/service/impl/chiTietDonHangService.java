package nguyenvanluc.service.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nguyenvanluc.converter.chiTietDonHangConverter;
import nguyenvanluc.dto.chiTietDonHangDTO;
import nguyenvanluc.entity.chiTietDonHangEntity;
import nguyenvanluc.repository.chiTietDonHangRepository;
import nguyenvanluc.service.IChiTietDonHangService;

@Service
public class chiTietDonHangService implements IChiTietDonHangService {
	@Autowired
	private chiTietDonHangRepository chiTietDonHangRepository;
	@Autowired
	private chiTietDonHangConverter chiTietDonHangConverter;

	@Override
	public chiTietDonHangDTO save(chiTietDonHangDTO chiTietDonHangDTO) {
		chiTietDonHangEntity chiTietDonHangEntity =  chiTietDonHangConverter.toEntity(chiTietDonHangDTO);
		chiTietDonHangEntity = chiTietDonHangRepository.save(chiTietDonHangEntity);
		return chiTietDonHangConverter.toDTO(chiTietDonHangEntity);
	}

	@Override
	public List<chiTietDonHangDTO> getById(int id) {
		List<chiTietDonHangEntity> chiTietDonHangEntity = chiTietDonHangRepository.findByDonHang_DonHangId(id);
		return chiTietDonHangConverter.toDTOList(chiTietDonHangEntity);
	}

}
