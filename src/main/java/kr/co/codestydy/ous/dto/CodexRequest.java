package kr.co.codestydy.ous.dto;

public record CodexRequest(
        String model,
        String prompt,
        double temperature
) {
    public static CodexRequest of(String model, String prompt, double temperature) {
        return new CodexRequest(model, prompt, temperature);
    }
}
