package com.hexaware.roadready.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.roadready.dto.RentalAgentDTO;
import com.hexaware.roadready.entity.RentalAgent;
import com.hexaware.roadready.repository.RentalAgentRepository;
import com.hexaware.roadready.service.RentalAgentService;

@Service
public class RentalAgentServiceImpl implements RentalAgentService {

    @Autowired
    private RentalAgentRepository rentalAgentRepository;

    @Override
    public RentalAgentDTO addAgent(RentalAgentDTO dto) {

        RentalAgent agent = new RentalAgent();

        agent.setAgentName(dto.getAgentName());
        agent.setEmail(dto.getEmail());
        agent.setPhone(dto.getPhone());
        agent.setExperience(dto.getExperience());

        RentalAgent savedAgent = rentalAgentRepository.save(agent);

        RentalAgentDTO responseDto = new RentalAgentDTO();

        responseDto.setAgentName(savedAgent.getAgentName());
        responseDto.setEmail(savedAgent.getEmail());
        responseDto.setPhone(savedAgent.getPhone());
        responseDto.setExperience(savedAgent.getExperience());

        return responseDto;
    }

    @Override
    public RentalAgentDTO updateAgent(Long agentId, RentalAgentDTO dto) {

        RentalAgent agent = rentalAgentRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        agent.setAgentName(dto.getAgentName());
        agent.setEmail(dto.getEmail());
        agent.setPhone(dto.getPhone());
        agent.setExperience(dto.getExperience());

        RentalAgent updatedAgent = rentalAgentRepository.save(agent);

        RentalAgentDTO responseDto = new RentalAgentDTO();

        responseDto.setAgentName(updatedAgent.getAgentName());
        responseDto.setEmail(updatedAgent.getEmail());
        responseDto.setPhone(updatedAgent.getPhone());
        responseDto.setExperience(updatedAgent.getExperience());

        return responseDto;
    }

    @Override
    public RentalAgentDTO getAgentById(Long agentId) {

        RentalAgent agent = rentalAgentRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        RentalAgentDTO dto = new RentalAgentDTO();

        dto.setAgentName(agent.getAgentName());
        dto.setEmail(agent.getEmail());
        dto.setPhone(agent.getPhone());
        dto.setExperience(agent.getExperience());

        return dto;
    }

    @Override
    public List<RentalAgentDTO> getAllAgents() {

        List<RentalAgent> agents = rentalAgentRepository.findAll();

        List<RentalAgentDTO> dtoList = new ArrayList<>();

        for (RentalAgent agent : agents) {

            RentalAgentDTO dto = new RentalAgentDTO();

            dto.setAgentName(agent.getAgentName());
            dto.setEmail(agent.getEmail());
            dto.setPhone(agent.getPhone());
            dto.setExperience(agent.getExperience());

            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public void deleteAgent(Long agentId) {

        rentalAgentRepository.deleteById(agentId);
    }
}