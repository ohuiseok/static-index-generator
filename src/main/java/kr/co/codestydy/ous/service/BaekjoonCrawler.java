package kr.co.codestydy.ous.service;

import kr.co.codestydy.ous.dto.ExampleContent;
import kr.co.codestydy.ous.dto.ProblemContent;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BaekjoonCrawler {

    public ProblemContent fetch(int id) {

        try {
            String url = "https://www.acmicpc.net/problem/" + id;

            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 "
                            + "(KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36")
                    .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
                    .header("Accept-Language", "ko-KR,ko;q=0.9,en-US;q=0.8,en;q=0.7")
                    .referrer("https://www.google.com")
                    .ignoreContentType(true)
                    .ignoreHttpErrors(true)
                    .timeout(6000)
                    .get();


            // 설명
            String description = doc.select("#problem_description").text();
            String input = doc.select("#problem_input").text();
            String output = doc.select("#problem_output").text();

            // 모든 예제 입력/출력
            List<String> inputs = doc.select("pre[id^=sample-input]").eachText();
            List<String> outputs = doc.select("pre[id^=sample-output]").eachText();
            Elements tds = doc.select("#problem-info td");

            String timeLimit = tds.size() > 0 ? tds.get(0).text().trim() : "정보 없음";
            String memoryLimit = tds.size() > 1 ? tds.get(1).text().trim() : "정보 없음";


            return new ProblemContent(
                    description,
                    input,
                    output,
                    new ExampleContent(inputs, outputs),
                    timeLimit,
                    memoryLimit

            );

        } catch (Exception e) {
            throw new RuntimeException("BOJ 크롤링 실패: " + id, e);
        }
    }
}
