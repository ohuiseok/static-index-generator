package kr.co.codestydy.ous.dto;

public record FinalAnalysisResult(
        SolvedAcProblemResponse solved,
        ProblemContent content,
        String analysisJson
) {}
