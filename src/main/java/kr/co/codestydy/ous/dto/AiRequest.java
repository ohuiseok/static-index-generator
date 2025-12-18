package kr.co.codestydy.ous.dto;

import java.util.List;

public record AiRequest(
        String model,
        List<Message> messages,
        double temperature
) {

    public static AiRequest of(String model, String prompt, double temperature) {
        return new AiRequest(
                model,
                List.of(new Message("user", prompt)),
                temperature
        );
    }

    public record Message(String role, String content) {}
}
