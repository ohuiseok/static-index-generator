package kr.co.codestydy.ous.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SolvedAcProblemResponse(
        int problemId,
        String titleKo,
        int level,
        List<Tag> tags
) {
    public record Tag(String key, String displayNameKo) {}
}
