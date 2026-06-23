package com.hexaware.roadready.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.roadready.dto.BrandDTO;
import com.hexaware.roadready.entity.Brand;
import com.hexaware.roadready.repository.BrandRepository;
import com.hexaware.roadready.service.BrandService;

@Service
public class BrandServiceImpl implements BrandService {

    @Autowired
    private BrandRepository brandRepository;

    @Override
    public BrandDTO addBrand(BrandDTO dto) {

        Brand brand = new Brand();

        brand.setBrandName(dto.getBrandName());
        brand.setCountry(dto.getCountry());

        Brand savedBrand = brandRepository.save(brand);

        BrandDTO responseDto = new BrandDTO();

        responseDto.setBrandName(savedBrand.getBrandName());
        responseDto.setCountry(savedBrand.getCountry());

        return responseDto;
    }

    @Override
    public BrandDTO updateBrand(Long brandId, BrandDTO dto) {

        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        brand.setBrandName(dto.getBrandName());
        brand.setCountry(dto.getCountry());

        Brand updatedBrand = brandRepository.save(brand);

        BrandDTO responseDto = new BrandDTO();

        responseDto.setBrandName(updatedBrand.getBrandName());
        responseDto.setCountry(updatedBrand.getCountry());

        return responseDto;
    }

    @Override
    public BrandDTO getBrandById(Long brandId) {

        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        BrandDTO dto = new BrandDTO();

        dto.setBrandName(brand.getBrandName());
        dto.setCountry(brand.getCountry());

        return dto;
    }

    @Override
    public List<BrandDTO> getAllBrands() {

        List<Brand> brands = brandRepository.findAll();

        List<BrandDTO> dtoList = new ArrayList<>();

        for (Brand brand : brands) {

            BrandDTO dto = new BrandDTO();

            dto.setBrandName(brand.getBrandName());
            dto.setCountry(brand.getCountry());

            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public void deleteBrand(Long brandId) {

        brandRepository.deleteById(brandId);
    }
}