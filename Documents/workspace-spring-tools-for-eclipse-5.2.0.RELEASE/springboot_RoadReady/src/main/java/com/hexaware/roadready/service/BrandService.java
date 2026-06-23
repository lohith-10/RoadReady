package com.hexaware.roadready.service;

import java.util.List;

import com.hexaware.roadready.dto.BrandDTO;

public interface BrandService {

    BrandDTO addBrand(BrandDTO dto);

    BrandDTO updateBrand(Long brandId, BrandDTO dto);

    BrandDTO getBrandById(Long brandId);

    List<BrandDTO> getAllBrands();

    void deleteBrand(Long brandId);

}