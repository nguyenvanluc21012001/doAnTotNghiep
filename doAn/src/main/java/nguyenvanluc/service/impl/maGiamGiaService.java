package nguyenvanluc.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nguyenvanluc.converter.maGiamGiaConverter;
import nguyenvanluc.dto.maGiamGiaDTO;
import nguyenvanluc.entity.maGiamGiaEntity;
import nguyenvanluc.repository.maGiamGiaRepository;
import nguyenvanluc.service.IMaGiamGiaService;

@Service
public class maGiamGiaService implements IMaGiamGiaService{
    @Autowired
    private maGiamGiaRepository maGiamGiaRepository;
    @Autowired
    private maGiamGiaConverter maGiamGiaConverter;
    
	@Override
	public maGiamGiaDTO getByNgay(int ngay) {
		maGiamGiaEntity maGiamGiaEntity=maGiamGiaRepository.findByNgayTrongThang(ngay);
		return maGiamGiaConverter.toDTO(maGiamGiaEntity);
	}

}
