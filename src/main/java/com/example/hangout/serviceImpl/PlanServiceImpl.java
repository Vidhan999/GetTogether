//package com.example.hangout.serviceImpl;
//
//import com.example.hangout.dto.*;
//import com.example.hangout.model.CustomerInfo;
//import com.example.hangout.model.Plan;
//
//import com.example.hangout.repository.CustomerInfoRepository;
//import com.example.hangout.repository.PlanRepository;
//import com.example.hangout.repository.CustomerInfoRepository;
//import com.example.hangout.service.PlanService;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class PlanServiceImpl implements PlanService {
//
//    private final PlanRepository planRepository;
//    private final CustomerInfoRepository userRepository;
//
//    @Override
//    public PlanResponseDto createPlan(PlanRequestDto dto) {
//
//
//        CustomerInfo host = userRepository.findById(dto.getHostUserId())
//                .orElseThrow(() -> new RuntimeException("Host user not found"));
//
//        Plan plan = Plan.builder()
//                .hostCustomerInfo(host)
//                .title(dto.getTitle())
//                .description(dto.getDescription())
//                .type(dto.getType())
//                .datetimeStart(dto.getDatetimeStart())
//                .datetimeEnd(dto.getDatetimeEnd())
//                .locationName(dto.getLocationName())
//                .lat(dto.getLat())
//                .lng(dto.getLng())
//                .maxParticipants(dto.getMaxParticipants())
//                .costPerPerson(dto.getCostPerPerson())
//                .joinPolicy(Plan.JoinPolicy.valueOf(dto.getJoinPolicy().toUpperCase()))
//                .build();
//
//
//        return toResponseDto(planRepository.save(plan));
//    }
//
//    @Override
//    public PlanResponseDto getPlanById(Long id) {
//        Plan plan = planRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Plan not found"));
//
//        return toResponseDto(plan);
//    }
//
//    @Override
//    public List<PlanResponseDto> getPlansByTitle(String title) {
//
//        List<Plan> plans = planRepository.findByTitleContainingIgnoreCase(title);
//
//        return plans.stream()
//                .map(this::toResponseDto)
//                .toList();
//    }
//
//
//    @Override
//    public List<PlanResponseDto> getAllPlans() {
//        return planRepository.findAll()
//                .stream()
//                .map(this::toResponseDto)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public PlanResponseDto updatePlan(Long id, PlanRequestDto dto) {
//        Plan plan = planRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Plan not found"));
//
//        plan.setTitle(dto.getTitle());
//        plan.setDescription(dto.getDescription());
//        plan.setType(dto.getType());
//        plan.setDatetimeStart(dto.getDatetimeStart());
//        plan.setDatetimeEnd(dto.getDatetimeEnd());
//        plan.setLocationName(dto.getLocationName());
//        plan.setLat(dto.getLat());
//        plan.setLng(dto.getLng());
//        plan.setMaxParticipants(dto.getMaxParticipants());
//        plan.setCostPerPerson(dto.getCostPerPerson());
//        plan.setJoinPolicy(Plan.JoinPolicy.valueOf(dto.getJoinPolicy().toUpperCase()));
//
//        return toResponseDto(planRepository.save(plan));
//    }
//
//    @Override
//    public void deletePlan(Long id) {
//        planRepository.deleteById(id);
//    }
//
//
//    private PlanResponseDto toResponseDto(Plan p) {
//        PlanResponseDto dto = new PlanResponseDto();
//
//        dto.setId(p.getId());
//        dto.setHostcustomerInfoId(p.getHostcustomerInfo().getId());
//        dto.setHostCustomerInfoName(p.getHostCustomerInfo().getName());
//        dto.setTitle(p.getTitle());
//        dto.setDescription(p.getDescription());
//        dto.setType(p.getType());
//        dto.setDatetimeStart(p.getDatetimeStart());
//        dto.setDatetimeEnd(p.getDatetimeEnd());
//        dto.setLocationName(p.getLocationName());
//        dto.setLat(p.getLat());
//        dto.setLng(p.getLng());
//        dto.setMaxParticipants(p.getMaxParticipants());
//        dto.setCostPerPerson(p.getCostPerPerson());
//        dto.setJoinPolicy(p.getJoinPolicy().toString());
//
//        return dto;
//    }
//}
