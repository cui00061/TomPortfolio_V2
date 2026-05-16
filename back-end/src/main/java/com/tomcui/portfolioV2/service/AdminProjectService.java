package com.tomcui.portfolioV2.service;

import com.tomcui.portfolioV2.dto.ProjectDto;
import com.tomcui.portfolioV2.dto.ProjectRequest;
import com.tomcui.portfolioV2.model.Project;
import com.tomcui.portfolioV2.repository.ProjectRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AdminProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectService projectService;

    public AdminProjectService(ProjectRepository projectRepository, ProjectService projectService) {
        this.projectRepository = projectRepository;
        this.projectService = projectService;
    }

    public ProjectDto create(ProjectRequest req) {
        Project p = new Project();
        applyRequest(p, req);
        return projectService.toDto(projectRepository.save(p));
    }

    public ProjectDto update(Long id, ProjectRequest req) {
        if (id == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        Project p = projectRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        applyRequest(p, req);
        return projectService.toDto(projectRepository.save(p));
    }

    public void delete(Long id) {
        if (id == null || !projectRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        projectRepository.deleteById(id);
    }

    private void applyRequest(Project p, ProjectRequest req) {
        p.setNum(req.num());
        p.setTitle(req.title());
        p.setDescription(req.description());
        p.setTags(req.tags());
        p.setLink(req.link());
        p.setLinkText(req.linkText());
        p.setExternal(req.external() != null && req.external());
        p.setImageUrls(req.imageUrls());
        p.setDisplayOrder(req.displayOrder() != null ? req.displayOrder() : 0);
        p.setOverview(req.overview());
        p.setWhatBuilt(req.whatBuilt());
        p.setWhatLearned(req.whatLearned());
        p.setTechDetails(req.techDetails());
        p.setAdditionalInfo(req.additionalInfo());
    }
}
