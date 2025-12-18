package kr.co.codestydy.ous.dto;

import java.util.List;

public record SolvedInfo(
        int problemId,
        String titleKo,
        int level,
        List<TagInfo> tags
) {}

