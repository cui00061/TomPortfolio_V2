package com.tomcui.portfolioV2.dto;

public record ProjectRequest(
        String num,
        String title,
        String description,
        String tags,
        String link,
        String linkText,
        Boolean external,
        String imageUrls,
        Integer displayOrder,
        String overview,
        String whatBuilt,
        String whatLearned,
        String techDetails,
        String additionalInfo
) {}
