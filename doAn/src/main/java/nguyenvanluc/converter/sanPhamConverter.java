package nguyenvanluc.converter;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import nguyenvanluc.dto.sanPhamDTO;
import nguyenvanluc.dto.themSanPhamDTO;
import nguyenvanluc.entity.anhEntity;
import nguyenvanluc.entity.danhMucEntity;
import nguyenvanluc.entity.sanPhamEntity;
import nguyenvanluc.repository.anhRepository;
import nguyenvanluc.repository.danhMucRepository;


@Component
public class sanPhamConverter {
	@Autowired
	private anhRepository anhRepository;
	@Autowired
	private danhMucRepository danhMucRepository;

	public sanPhamEntity toEntity(sanPhamDTO dto) {
		sanPhamEntity entity = new sanPhamEntity();
		entity.setTieuDe(dto.getTieuDe());
		entity.setGiaBan(dto.getGiaBan());
		entity.setGiaGoc(dto.getGia());
		entity.setMoTaSanPham(dto.getMoTaSanPham());
		entity.setTonTai(dto.getTonTai());
		anhEntity anhEntity = anhRepository.findById(dto.getAnhId()).orElse(null);
		entity.setAnh(anhEntity);
		danhMucEntity danhMucEntity = danhMucRepository.findById(dto.getDanhMucId()).orElse(null);
		entity.setDanhMuc(danhMucEntity);
		return entity;
	}
	
	public sanPhamEntity toEntity1(themSanPhamDTO dto) {
		sanPhamEntity entity = new sanPhamEntity();
		entity.setTieuDe(dto.getTieuDe());
		entity.setGiaBan(dto.getGiaBan());
		entity.setGiaGoc(dto.getGia());
		entity.setMoTaSanPham(dto.getMoTaSanPham());
		anhEntity anhEntity = anhRepository.findById(dto.getAnhId()).orElse(null);
		entity.setAnh(anhEntity);
		danhMucEntity danhMucEntity = danhMucRepository.findById(dto.getDanhMucId()).orElse(null);
		entity.setDanhMuc(danhMucEntity);
		return entity;
	}
	
	
	
	public sanPhamDTO toDTO(sanPhamEntity entity) {
		sanPhamDTO dto = new sanPhamDTO();
		if (entity.getId()!=0) {
			dto.setId(entity.getId());
		}
		dto.setTieuDe(entity.getTieuDe());
		dto.setGiaBan(entity.getGiaBan());
		dto.setGia(entity.getGiaGoc());
		dto.setMoTaSanPham(entity.getMoTaSanPham());
		dto.setTonTai(entity.getTonTai());
		dto.setAnhId(entity.getAnh().getId());
		dto.setDanhMucId(entity.getDanhMuc().getId());
		return dto;
	}
	
	public sanPhamEntity toEntity(sanPhamDTO dto, sanPhamEntity entity) {
		//entity.setId(dto.getId());
		entity.setTieuDe(dto.getTieuDe());
		entity.setGiaBan(dto.getGiaBan());
		entity.setGiaGoc(dto.getGia());
		entity.setMoTaSanPham(dto.getMoTaSanPham());
		entity.setTonTai(dto.getTonTai());
		anhEntity anhEntity = anhRepository.findById(dto.getAnhId()).orElse(null);
		entity.setAnh(anhEntity);
		danhMucEntity danhMucEntity = danhMucRepository.findById(dto.getDanhMucId()).orElse(null);
		entity.setDanhMuc(danhMucEntity);
		return entity;
	}
	
	public sanPhamEntity toEntity1(themSanPhamDTO dto, sanPhamEntity entity) {
		//entity.setId(dto.getId());
		entity.setTieuDe(dto.getTieuDe());
		entity.setGiaBan(dto.getGiaBan());
		entity.setGiaGoc(dto.getGia());
		entity.setMoTaSanPham(dto.getMoTaSanPham());
		anhEntity anhEntity = anhRepository.findById(dto.getAnhId()).orElse(null);
		entity.setAnh(anhEntity);
		danhMucEntity danhMucEntity = danhMucRepository.findById(dto.getDanhMucId()).orElse(null);
		entity.setDanhMuc(danhMucEntity);
		return entity;
	}
	public List<sanPhamDTO> toDTOList(List<sanPhamEntity> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
