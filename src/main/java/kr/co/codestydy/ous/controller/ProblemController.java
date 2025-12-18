package kr.co.codestydy.ous.controller;

import kr.co.codestydy.ous.dto.FinalAnalysisResult;
import kr.co.codestydy.ous.service.HtmlService;
import kr.co.codestydy.ous.service.ProblemAnalysisService;
import kr.co.codestydy.ous.service.S3UploaderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/problems")
public class ProblemController {

    private final ProblemAnalysisService analysisService;
    private final HtmlService htmlService;
    private final S3UploaderService s3UploaderService;

    public ProblemController(ProblemAnalysisService analysisService, HtmlService htmlService, S3UploaderService s3UploaderService) {
        this.analysisService = analysisService;
        this.htmlService = htmlService;
        this.s3UploaderService = s3UploaderService;
    }

    @GetMapping("/export/html")
    public ResponseEntity<String> exportHtml() throws IOException {
        List<FinalAnalysisResult> results = analysisService.analyzeAll();
        String htmlValue = htmlService.buildHtml(results);
        s3UploaderService.uploadOrReplaceIndexHtml(htmlValue);
        return ResponseEntity.ok(htmlValue);
    }

}

