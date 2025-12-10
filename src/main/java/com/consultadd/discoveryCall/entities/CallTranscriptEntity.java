package com.consultadd.discoveryCall.entities;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "analysed_calls")
public class CallTranscriptEntity {

    @Id
    private String id;
    private String companyName;
    private String stage;
    private String notesLink;
    private String createdAt;

    // Company Classification
    private CompanyClassification companyClassification;

    // Call Details
    private String callSummary;
    private ClientRepresentative clientRepresentative;
    private String consultAddRepresentative;

    // Problems & Solutions
    private List<ClientProblem> clientProblems;
    private List<SolutionPitched> solutionsPitched;

    // Additional Information
    private List<CompetitorMention> competitorsMentioned;
    private List<SummaryRow> summaryRows;
    private String solutionDelivered;
    private List<String> keyTakeaways;
    private List<String> followUpActions;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CompanyClassification {
        private String domain;           // Company website (e.g., "chaosium.com")
        private String industry;         // Standardized enum (e.g., "MEDIA_ENTERTAINMENT")
        private String subIndustry;      // Specific description (e.g., "Tabletop Gaming")
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ClientRepresentative {
        private String name;
        private String title;
        private String department;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ClientProblem {
        private String problemStatement;
        private String tag;              // "Immediate Problem" or "Long-Term Problem"
        private String category;         // Process inefficiency, Customer experience gaps, etc.
        private String industryContext;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SolutionPitched {
        private String solutionDescription;
        private String addressedProblem;
        private String fitLabel;         // "Immediate Fit" or "Future Fit"
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CompetitorMention {
        private String competitorName;
        private String context;
        private String sentiment;        // "Positive", "Neutral", "Negative"
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SummaryRow {
        private String problem;
        private String solutionPitched;
        private String clientObjection;
        private String objectionHandling;
        private String clientReaction;
    }
}
