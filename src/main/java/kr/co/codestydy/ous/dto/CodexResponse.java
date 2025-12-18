package kr.co.codestydy.ous.dto;

import java.util.List;

public record CodexResponse(
        List<Choice> choices
) {
    public record Choice(
            String text,
            int index,
            String finish_reason
    ) {}
}
