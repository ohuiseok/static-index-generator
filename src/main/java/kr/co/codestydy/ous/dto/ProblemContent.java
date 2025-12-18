package kr.co.codestydy.ous.dto;

public record ProblemContent(
        String description,
        String input,
        String output,
        ExampleContent examples,
        String timeLimit,
        String memoryLimit
) {}
