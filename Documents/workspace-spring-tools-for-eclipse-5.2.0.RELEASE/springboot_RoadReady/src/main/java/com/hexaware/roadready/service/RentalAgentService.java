package com.hexaware.roadready.service;

import java.util.List;

import com.hexaware.roadready.dto.RentalAgentDTO;

public interface RentalAgentService {

    RentalAgentDTO addAgent(RentalAgentDTO dto);

    RentalAgentDTO updateAgent(Long agentId, RentalAgentDTO dto);

    RentalAgentDTO getAgentById(Long agentId);

    List<RentalAgentDTO> getAllAgents();

    void deleteAgent(Long agentId);
}