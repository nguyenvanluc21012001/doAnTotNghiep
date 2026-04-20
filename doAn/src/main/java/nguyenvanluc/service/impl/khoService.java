package nguyenvanluc.service.impl;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import nguyenvanluc.converter.khoConverter;
import nguyenvanluc.dto.khoDTO;
import nguyenvanluc.entity.khoEntity;
import nguyenvanluc.repository.khoRepository;
import nguyenvanluc.service.IKhoService;

@Service
public class khoService implements IKhoService{
	@Autowired
    private khoRepository khoRepository;
	@Autowired
    private khoConverter khoConverter;
    
	@Override
	public Integer getById(int sanPhamId, int sizeId) {
		khoEntity entity = khoRepository.findBySanPham_IdAndSize_Id(sanPhamId,sizeId);
		if(entity == null){
		    return 0;
		}
	    return khoConverter.toDTO(entity).getSoLuong();
	}

	@Override
	public List<khoDTO> getAll() {
		List<khoEntity> khoEntity = khoRepository.findAll();
		return khoConverter.toDTOList(khoEntity);
	}

	@Override
	public khoDTO save(khoDTO khoDTO) {
		khoEntity khoEntity =  khoConverter.toEntity(khoDTO);
		khoEntity = khoRepository.save(khoEntity);
		return khoConverter.toDTO(khoEntity);
	}

	@Override
	public List<khoDTO> getBySanPham(int id) {
		List<khoEntity> khoEntity = khoRepository.findBySanPham_Id(id);
		System.out.println(khoEntity);
	    return khoConverter.toDTOList(khoEntity);
	}

	@Override
	public void update(khoDTO khoDTO) {

	    khoEntity entity = khoRepository
	        .findBySanPham_IdAndSize_Id(khoDTO.getSanPhamId(), khoDTO.getSizeId());

	    if (entity != null) {
	        entity.setSoLuongTonKho(khoDTO.getSoLuong());
	        khoRepository.save(entity);
	    }
		
	}
	
	

}
