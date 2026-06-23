package com.hexaware.roadready.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.roadready.dto.RentalAgentDTO;
import com.hexaware.roadready.service.RentalAgentService;

@RestController
@RequestMapping("/agents")
public class RentalAgentController {

    @Autowired
    private RentalAgentService rentalAgentService;

    @PostMapping("/add")
    public RentalAgentDTO addAgent(@RequestBody RentalAgentDTO dto) {
        return rentalAgentService.addAgent(dto);
    }

    @PutMapping("/update/{agentId}")
    public RentalAgentDTO updateAgent(@PathVariable Long agentId,
                                      @RequestBody RentalAgentDTO dto) {
        return rentalAgentService.updateAgent(agentId, dto);
    }

    @GetMapping("/{agentId}")
    public RentalAgentDTO getAgentById(@PathVariable Long agentId) {
        return rentalAgentService.getAgentById(agentId);
    }

    @GetMapping("/all")
    public List<RentalAgentDTO> getAllAgents() {
        return rentalAgentService.getAllAgents();
    }

    @DeleteMapping("/delete/{agentId}")
    public void deleteAgent(@PathVariable Long agentId) {
        rentalAgentService.deleteAgent(agentId);
    }
}