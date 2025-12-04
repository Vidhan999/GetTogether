//package com.example.hangout.controller;
//
//import com.example.hangout.dto.*;
//import com.example.hangout.service.PlanService;
//
//
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/plans")
//
//public class PlanController {
//
//    private final PlanService planService;
//    public PlanController(PlanService planService) {
//        this.planService = planService;
//    }
//
//
//    @PostMapping("/insert")
//    public ResponseEntity<PlanResponseDto> create(@RequestBody PlanRequestDto dto) {
//        return ResponseEntity.ok(planService.createPlan(dto));
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<PlanResponseDto> getById(@PathVariable Long id) {
//        return ResponseEntity.ok(planService.getPlanById(id));
//    }
//
//    @GetMapping("/all")
//    public ResponseEntity<List<PlanResponseDto>> getAll() {
//        return ResponseEntity.ok(planService.getAllPlans());
//    }
//
//    @GetMapping("/search")
//    public ResponseEntity<List<PlanResponseDto>> getPlansByName(@RequestParam String title) {
//        return ResponseEntity.ok(planService.getPlansByTitle(title));
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<PlanResponseDto> update(@PathVariable Long id, @RequestBody PlanRequestDto dto) {
//        return ResponseEntity.ok(planService.updatePlan(id, dto));
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<String> delete(@PathVariable Long id) {
//        planService.deletePlan(id);
//        return ResponseEntity.ok("Plan deleted successfully");
//    }
//}
