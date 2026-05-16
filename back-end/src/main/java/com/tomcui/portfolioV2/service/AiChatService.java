package com.tomcui.portfolioV2.service;

import com.tomcui.portfolioV2.repository.ProjectRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiChatService {

    private static final String SYSTEM_PROMPT = """
            You are an AI assistant representing Tom Cui on his personal portfolio website.
            Tom is a full-stack software engineer skilled in Java (Spring Boot), Vue 3, MySQL, and Spring AI.
            He is currently pursuing a degree in Computer Science and is passionate about building
            practical, well-engineered applications.

            Your job is to answer visitors' questions about Tom's background, skills, projects, and experience.
            Be friendly, concise, and professional. If you don't have enough information to answer a question,
            say so honestly — do not make things up.
            Do not answer questions unrelated to Tom or software engineering.
            Always respond in the same language the visitor uses.
            """;

    private final ChatClient chatClient;
    private final ProjectRepository projectRepository;

    public AiChatService(ChatClient chatClient, ProjectRepository projectRepository) {
        this.chatClient = chatClient;
        this.projectRepository = projectRepository;
    }

    public String chat(String userMessage) {
        String projectContext = buildProjectContext();

        String fullMessage = projectContext + "\n\nVisitor question: " + userMessage;

        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(fullMessage)
                .call()
                .content();
    }

    private String buildProjectContext() {
        var projects = projectRepository.findAllByOrderByDisplayOrderAsc();
        if (projects.isEmpty()) return "";

        StringBuilder sb = new StringBuilder("[Tom's Projects]\n");
        for (var p : projects) {
            sb.append("- ").append(p.getTitle());
            if (p.getTags() != null && !p.getTags().isBlank()) {
                sb.append(" | Tech: ").append(p.getTags());
            }
            if (p.getDescription() != null && !p.getDescription().isBlank()) {
                sb.append(" | ").append(p.getDescription());
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
