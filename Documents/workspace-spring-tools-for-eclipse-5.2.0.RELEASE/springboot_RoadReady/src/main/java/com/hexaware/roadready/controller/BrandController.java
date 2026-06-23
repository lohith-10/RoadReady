package com.hexaware.roadready.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.roadready.dto.BrandDTO;
import com.hexaware.roadready.service.BrandService;

@RestController
@RequestMapping("/brands")
public class BrandController {

    @Autowired
    private BrandService brandService;

    @PostMapping("/add")
    public BrandDTO addBrand(@RequestBody BrandDTO dto) {
        return brandService.addBrand(dto);
    }

    @PutMapping("/update/{brandId}")
    public BrandDTO updateBrand(@PathVariable Long brandId,
                                @RequestBody BrandDTO dto) {
        return brandService.updateBrand(brandId, dto);
    }

    @GetMapping("/{brandId}")
    public BrandDTO getBrandById(@PathVariable Long brandId) {
        return brandService.getBrandById(brandId);
    }

    @GetMapping("/all")
    public List<BrandDTO> getAllBrands() {
        return brandService.getAllBrands();
    }

    @DeleteMapping("/delete/{brandId}")
    public void deleteBrand(@PathVariable Long brandId) {
        brandService.deleteBrand(brandId);
    }

}