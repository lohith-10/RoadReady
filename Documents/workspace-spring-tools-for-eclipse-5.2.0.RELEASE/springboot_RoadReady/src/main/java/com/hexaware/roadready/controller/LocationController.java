package com.hexaware.roadready.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.roadready.dto.LocationDTO;
import com.hexaware.roadready.service.LocationService;

@RestController
@RequestMapping("/locations")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @PostMapping("/add")
    public LocationDTO addLocation(@RequestBody LocationDTO dto) {
        return locationService.addLocation(dto);
    }

    @PutMapping("/update/{locationId}")
    public LocationDTO updateLocation(@PathVariable Long locationId,
                                      @RequestBody LocationDTO dto) {
        return locationService.updateLocation(locationId, dto);
    }

    @GetMapping("/{locationId}")
    public LocationDTO getLocationById(@PathVariable Long locationId) {
        return locationService.getLocationById(locationId);
    }

    @GetMapping("/all")
    public List<LocationDTO> getAllLocations() {
        return locationService.getAllLocations();
    }

    @DeleteMapping("/delete/{locationId}")
    public void deleteLocation(@PathVariable Long locationId) {
        locationService.deleteLocation(locationId);
    }
}