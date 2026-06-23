package com.hexaware.roadready.service;

import java.util.List;

import com.hexaware.roadready.dto.LocationDTO;

public interface LocationService {

    LocationDTO addLocation(LocationDTO dto);

    LocationDTO updateLocation(Long locationId, LocationDTO dto);

    LocationDTO getLocationById(Long locationId);

    List<LocationDTO> getAllLocations();

    void deleteLocation(Long locationId);

}