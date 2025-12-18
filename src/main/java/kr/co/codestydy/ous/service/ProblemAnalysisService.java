package kr.co.codestydy.ous.service;

import kr.co.codestydy.ous.dto.AiAnalysisResponse;
import kr.co.codestydy.ous.dto.FinalAnalysisResult;
import kr.co.codestydy.ous.dto.ProblemContent;
import kr.co.codestydy.ous.dto.SolvedAcProblemResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ProblemAnalysisService {

    private final PickedService pickedService;
    private final SolvedAcService solvedAcService;
    private final BaekjoonCrawler crawler;
    private final AiAnalysisService aiService;

    public ProblemAnalysisService(
            PickedService pickedService,
            SolvedAcService solvedAcService,
            BaekjoonCrawler crawler,
            AiAnalysisService aiService
    ) {
        this.pickedService = pickedService;
        this.solvedAcService = solvedAcService;
        this.crawler = crawler;
        this.aiService = aiService;
    }

    public List<FinalAnalysisResult> analyzeAll() {

        List<Integer> ids = pickedService.fetchPickedProblems();

        List<FinalAnalysisResult> results = new ArrayList<>();


        for (Integer id : ids) {

            SolvedAcProblemResponse solved = solvedAcService.fetch(id);

            ProblemContent content = crawler.fetch(id);

            AiAnalysisResponse ai = aiService.analyzeAutoSolve(solved, content);

            String finalContent = ai.choices().get(0).message().content();

            results.add(new FinalAnalysisResult(solved, content, finalContent));

        }

        return results;
    }
}
