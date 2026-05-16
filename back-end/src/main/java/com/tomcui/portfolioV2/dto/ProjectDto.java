package com.tomcui.portfolioV2.dto;

import java.util.List;

/**
 * Data Transfer Object sent to the frontend as JSON.
 * Uses a Java record (immutable, no boilerplate).
 *
 * Matches the shape the Vue ProjectCase component expects:
 * { id, num, title, description, tags[], link, linkText, external, imageUrls[], displayOrder }
 */
public record ProjectDto(
        Long id,
        String num,
        String title,
        String description,
        List<String> tags,
        String link,
        String linkText,
        boolean external,
        List<String> imageUrls,
        Integer displayOrder,
        String overview,
        String whatBuilt,
        String whatLearned,
        String techDetails,
        String additionalInfo
) {}
