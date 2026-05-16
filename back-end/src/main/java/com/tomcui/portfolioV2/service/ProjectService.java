package com.tomcui.portfolioV2.service;

import com.tomcui.portfolioV2.dto.ProjectDto;
import com.tomcui.portfolioV2.model.Project;
import com.tomcui.portfolioV2.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<ProjectDto> getAllProjects() {
        return projectRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(this::toDto)
                .toList();
    }

    public ProjectDto toDto(Project p) {
        List<String> tagList = splitComma(p.getTags());
        List<String> imageList = splitComma(p.getImageUrls());

        return new ProjectDto(
                p.getId(),
                p.getNum(),
                p.getTitle(),
                p.getDescription(),
                tagList,
                p.getLink(),
                p.getLinkText(),
                p.isExternal(),
                imageList,
                p.getDisplayOrder(),
                p.getOverview(),
                p.getWhatBuilt(),
                p.getWhatLearned(),
                p.getTechDetails(),
                p.getAdditionalInfo()
        );
    }

    private List<String> splitComma(String value) {
        if (value == null || value.isBlank()) return List.of();
        return Arrays.stream(value.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }
}
