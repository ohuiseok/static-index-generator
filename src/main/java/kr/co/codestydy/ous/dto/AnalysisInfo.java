package kr.co.codestydy.ous.dto;

import java.util.List;

public record AnalysisInfo(
        String summary,
        String algorithm,
        String timeComplexity,
        String spaceComplexity,
        List<String> stepExplanation,
        String rawContent
) {}
