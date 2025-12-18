package kr.co.codestydy.ous.dto;

import java.util.List;

public record ExampleContent(
        List<String> inputs,
        List<String> outputs
) {}

