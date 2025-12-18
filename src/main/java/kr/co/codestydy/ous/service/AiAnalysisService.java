package kr.co.codestydy.ous.service;

import kr.co.codestydy.ous.dto.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class AiAnalysisService {

    private final RestClient restClient;

    @Value("${external.ai.api-key}")
    private String apiKey;

    @Value("${external.ai.chat-url}")
    private String chatUrl;

    @Value("${external.ai.codex-url}")
    private String codexUrl;


    @Value("${external.ai.temperature}")
    private double temperature;

    public AiAnalysisService(RestClient restClient) {
        this.restClient = restClient;
    }

    public AiAnalysisResponse analyzeAutoSolve(
            SolvedAcProblemResponse solved,
            ProblemContent content
    ) {

        String prompt = buildAutoSolvePrompt(solved, content);

        AiRequest request = AiRequest.of("gpt-4o", prompt, temperature);

        return restClient.post()
                .uri(chatUrl)
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .body(request)
                .retrieve()
                .body(AiAnalysisResponse.class);



    }

    private String buildAutoSolvePrompt(
            SolvedAcProblemResponse s,
            ProblemContent c
    ) {

        return """
        당신은 백준 문제 풀이 전문가입니다.
        
        [문제 번호] %d
        [문제 제목] %s
        [난이도] %d
        [태그] %s
        
        [문제 설명]
        %s
        
        [입력]
        %s
        
        [출력]
        %s
        
        [예제 입력들]
        %s
        
        [예제 출력들]
        %s
        
        [시간 제한]
        %s
        
        [메모리 제한]
        %s
        
        
        ## 1단계: 정답 Java 코드 생성
        반드시 아래 형식을 만족해야 합니다.
        
        - public class Main
        - BufferedReader와 StringBuilder 권장
        - 주석/설명 없이 코드만
        - 온라인 저지 기준에서 동작
        - 시간 초과가 발생하지 않아야 한다.
        - 컴파일 오류가 나서는 안된다.
        
        코드는 반드시 다음과 같이 감싸서 출력하세요:
        
        ```java
        //solution
        <java code>
        ```
        
        ## 2단계: 생성된 코드 분석
        다음 JSON을 한글로 출력하세요.
        
        {
          "summary": "",
          "algorithm": "",
          "timeComplexity": "",
          "spaceComplexity": "",
          "stepExplanation": [],
          "mistakes": [],
          "optimizations": []
        }
        """.formatted(
                s.problemId(),
                s.titleKo(),
                s.level(),
                s.tags(),
                c.description(),
                c.input(),
                c.output(),
                c.examples().inputs(),
                c.examples().outputs(),
                c.timeLimit(),
                c.memoryLimit()
        );
    }


}
