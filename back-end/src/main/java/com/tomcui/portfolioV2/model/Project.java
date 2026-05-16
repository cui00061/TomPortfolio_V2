package com.tomcui.portfolioV2.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 10)
    private String num;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    /** Comma-separated tech tags, e.g. "Vue 3,Spring Boot,MySQL" */
    @Column(columnDefinition = "TEXT")
    private String tags;

    private String link;

    @Column(name = "link_text")
    private String linkText;

    private boolean external;

    /** Comma-separated image URLs, e.g. "/uploads/a.jpg,/uploads/b.jpg" */
    @Column(name = "image_url", columnDefinition = "TEXT")
    private String imageUrls;

    @Column(name = "display_order")
    private Integer displayOrder;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(columnDefinition = "TEXT")
    private String overview;

    @Column(name = "what_built", columnDefinition = "TEXT")
    private String whatBuilt;

    @Column(name = "what_learned", columnDefinition = "TEXT")
    private String whatLearned;

    @Column(name = "tech_details", columnDefinition = "TEXT")
    private String techDetails;

    @Column(name = "additional_info", columnDefinition = "TEXT")
    private String additionalInfo;

    // JPA requires a no-arg constructor
    public Project() {}

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId()                   { return id; }
    public String getNum()                { return num; }
    public String getTitle()              { return title; }
    public String getDescription()        { return description; }
    public String getTags()               { return tags; }
    public String getLink()               { return link; }
    public String getLinkText()           { return linkText; }
    public boolean isExternal()           { return external; }
    public String getImageUrls()          { return imageUrls; }
    public Integer getDisplayOrder()      { return displayOrder; }
    public LocalDateTime getCreatedAt()   { return createdAt; }
    public String getOverview()           { return overview; }
    public String getWhatBuilt()          { return whatBuilt; }
    public String getWhatLearned()        { return whatLearned; }
    public String getTechDetails()        { return techDetails; }
    public String getAdditionalInfo()     { return additionalInfo; }

    public void setId(Long id)                        { this.id = id; }
    public void setNum(String num)                    { this.num = num; }
    public void setTitle(String title)                { this.title = title; }
    public void setDescription(String description)    { this.description = description; }
    public void setTags(String tags)                  { this.tags = tags; }
    public void setLink(String link)                  { this.link = link; }
    public void setLinkText(String linkText)          { this.linkText = linkText; }
    public void setExternal(boolean external)         { this.external = external; }
    public void setImageUrls(String imageUrls)        { this.imageUrls = imageUrls; }
    public void setDisplayOrder(Integer displayOrder) { this.displayOrder = displayOrder; }
    public void setOverview(String overview)          { this.overview = overview; }
    public void setWhatBuilt(String whatBuilt)        { this.whatBuilt = whatBuilt; }
    public void setWhatLearned(String whatLearned)    { this.whatLearned = whatLearned; }
    public void setTechDetails(String techDetails)    { this.techDetails = techDetails; }
    public void setAdditionalInfo(String additionalInfo) { this.additionalInfo = additionalInfo; }
}
