package kr.co.codestydy.ous.dto;

import java.util.List;

public record ProblemExamples(
        List<String> inputs,
        List<String> outputs
) {}
