package com.tomcui.portfolioV2.controller;

import com.tomcui.portfolioV2.dto.ProjectDto;
import com.tomcui.portfolioV2.dto.ProjectRequest;
import com.tomcui.portfolioV2.service.AdminProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/projects")
public class AdminProjectController {

    private final AdminProjectService adminProjectService;

    public AdminProjectController(AdminProjectService adminProjectService) {
        this.adminProjectService = adminProjectService;
    }

    @PostMapping
    public ResponseEntity<ProjectDto> create(@RequestBody ProjectRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminProjectService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectDto> update(@PathVariable Long id,
                                             @RequestBody ProjectRequest request) {
        return ResponseEntity.ok(adminProjectService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        adminProjectService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
