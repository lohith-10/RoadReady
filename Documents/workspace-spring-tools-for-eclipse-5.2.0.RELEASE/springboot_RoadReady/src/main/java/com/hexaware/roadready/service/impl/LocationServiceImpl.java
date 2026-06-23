package com.hexaware.roadready.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.roadready.dto.LocationDTO;
import com.hexaware.roadready.entity.Location;
import com.hexaware.roadready.repository.LocationRepository;
import com.hexaware.roadready.service.LocationService;

@Service
public class LocationServiceImpl implements LocationService {

    @Autowired
    private LocationRepository locationRepository;

    @Override
    public LocationDTO addLocation(LocationDTO dto) {

        Location location = new Location();

        location.setCity(dto.getCity());
        location.setState(dto.getState());
        location.setAddress(dto.getAddress());

        Location savedLocation = locationRepository.save(location);

        LocationDTO responseDto = new LocationDTO();

        responseDto.setCity(savedLocation.getCity());
        responseDto.setState(savedLocation.getState());
        responseDto.setAddress(savedLocation.getAddress());

        return responseDto;
    }

    @Override
    public LocationDTO updateLocation(Long locationId, LocationDTO dto) {

        Location location = locationRepository.findById(locationId)
                .orElseThrow(() -> new RuntimeException("Location not found"));

        location.setCity(dto.getCity());
        location.setState(dto.getState());
        location.setAddress(dto.getAddress());

        Location updatedLocation = locationRepository.save(location);

        LocationDTO responseDto = new LocationDTO();

        responseDto.setCity(updatedLocation.getCity());
        responseDto.setState(updatedLocation.getState());
        responseDto.setAddress(updatedLocation.getAddress());

        return responseDto;
    }

    @Override
    public LocationDTO getLocationById(Long locationId) {

        Location location = locationRepository.findById(locationId)
                .orElseThrow(() -> new RuntimeException("Location not found"));

        LocationDTO dto = new LocationDTO();

        dto.setCity(location.getCity());
        dto.setState(location.getState());
        dto.setAddress(location.getAddress());

        return dto;
    }

    @Override
    public List<LocationDTO> getAllLocations() {

        List<Location> locations = locationRepository.findAll();

        List<LocationDTO> dtoList = new ArrayList<>();

        for (Location location : locations) {

            LocationDTO dto = new LocationDTO();

            dto.setCity(location.getCity());
            dto.setState(location.getState());
            dto.setAddress(location.getAddress());

            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public void deleteLocation(Long locationId) {
        locationRepository.deleteById(locationId);
    }
}