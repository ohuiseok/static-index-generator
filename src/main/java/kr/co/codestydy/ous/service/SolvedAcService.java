package kr.co.codestydy.ous.service;

import kr.co.codestydy.ous.dto.SolvedAcProblemResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class SolvedAcService {

    @Value("${external.solved-ac.base-url}")
    private String baseUrl;

    private final RestClient restClient;

    public SolvedAcService(RestClient restClient) {
        this.restClient = restClient;
    }

    public SolvedAcProblemResponse fetch(int problemId) {
        return restClient.get()
                .uri(baseUrl + problemId)
                .retrieve()
                .body(SolvedAcProblemResponse.class);
    }
}
