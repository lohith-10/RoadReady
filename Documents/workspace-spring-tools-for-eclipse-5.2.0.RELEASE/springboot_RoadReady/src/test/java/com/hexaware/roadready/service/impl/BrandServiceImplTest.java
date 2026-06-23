package com.hexaware.roadready.service.impl;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.roadready.dto.BrandDTO;
import com.hexaware.roadready.service.BrandService;

@SpringBootTest
class BrandServiceImplTest {

    @Autowired
    private BrandService brandService;

    @Test
    void testAddBrand() {

        BrandDTO dto = new BrandDTO();

        dto.setBrandName("KIA");
        dto.setCountry("India");

        BrandDTO savedBrand = brandService.addBrand(dto);

        assertNotNull(savedBrand);
    }
}