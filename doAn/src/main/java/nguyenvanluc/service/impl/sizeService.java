package nguyenvanluc.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nguyenvanluc.dto.sizeDTO;
import nguyenvanluc.entity.sizeEntity;
import nguyenvanluc.repository.sizeRepository;
import nguyenvanluc.service.ISizeService;

@Service
public class sizeService implements ISizeService{
	@Autowired
    private sizeRepository sizeRepository;
	@Autowired
    private nguyenvanluc.converter.sizeConverter sizeConverter;
	@Override
	public List<sizeDTO> getAll() {
		List<sizeEntity> sizeEntity = sizeRepository.findAll();
		return sizeConverter.toDTOList(sizeEntity);
	}
}
