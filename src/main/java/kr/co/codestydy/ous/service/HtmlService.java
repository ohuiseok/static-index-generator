package kr.co.codestydy.ous.service;

import kr.co.codestydy.ous.dto.FinalAnalysisResult;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HtmlService {

    public String buildHtml(List<FinalAnalysisResult> items) {

        StringBuilder html = new StringBuilder();

        html.append("""
                <!DOCTYPE html>
                <html lang='ko'>
                <head>
                    <meta charset='UTF-8'>
                    <meta name='viewport' content='width=device-width, initial-scale=1.0'>
                    <title>문제 분석 결과</title>
                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            margin: 0;
                            padding: 20px;
                            background: #f7f7f7;
                        }
                        .container {
                            max-width: 900px;
                            margin: auto;
                        }
                        .card {
                            background: white;
                            padding: 20px;
                            margin-bottom: 20px;
                            border-radius: 10px;
                            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
                        }
                        .title {
                            font-size: 20px;
                            font-weight: bold;
                        }
                        .subtitle {
                            margin-top: 4px;
                            color: #333;
                        }
                        pre {
                            background: #eee;
                            padding: 15px;
                            white-space: pre-wrap;
                            overflow-x: auto;
                            border-radius: 8px;
                            margin-top: 15px;
                        }
                        .tag {
                            display: inline-block;
                            background: #444;
                            color: white;
                            padding: 3px 8px;
                            border-radius: 5px;
                            margin-right: 5px;
                            font-size: 12px;
                        }
                        a {
                          color: #000000;
                          text-decoration: none;
                        }
                    </style>
                </head>
                <body>
                    <div class='container'>
                """);

        for (FinalAnalysisResult r : items) {

            var solved = r.solved();
            var content = r.content();
            var analysis = r.analysisJson(); // ← String 그대로 출력

            html.append("<div class='card'>");

            // 문제 제목 및 번호
            html.append("<a href='https://www.acmicpc.net/problem/")
                    .append(solved.problemId())
                    .append("'><div class='title'>")
                    .append(solved.problemId())
                    .append(" - ")
                    .append(solved.titleKo())
                    .append("</div></a>");

            // solved.ac 태그
            html.append("<div class='subtitle'>난이도: ")
                    .append("<img src='https://static.solved.ac/tier_small/" + solved.level() +
                            ".svg' alt='tier' style='width: 20px; height: 20px; margin-left: 6px; vertical-align: middle;'>")
                    .append("</div>");


            for (var tag : solved.tags()) {
                html.append("<span class='tag'>").append(tag.key()).append("</span>");
            }

            // 문제 설명
            html.append("<h3>문제 설명</h3>");
            html.append("<p>").append(content.description()).append("</p>");

            // 입력
            html.append("<h3>입력</h3>");
            html.append("<pre>").append(content.input()).append("</pre>");

            // 출력
            html.append("<h3>출력</h3>");
            html.append("<pre>").append(content.output()).append("</pre>");

            // 예시
            html.append("<h3>예제 입출력</h3>");

            var examples = content.examples();
            if (examples != null) {
                int count = examples.inputs().size();
                for (int i = 0; i < count; i++) {
                    html.append("<p><b>입력 ").append(i + 1).append("</b></p>");
                    html.append("<pre>").append(examples.inputs().get(i)).append("</pre>");

                    html.append("<p><b>출력 ").append(i + 1).append("</b></p>");
                    html.append("<pre>").append(examples.outputs().get(i)).append("</pre>");
                }
            }

            // AI JSON 분석 그대로 출력
            html.append("<h3>AI 분석(JSON)</h3>");
            html.append("<pre>").append(analysis).append("</pre>");

            html.append("</div>"); // card
        }

        html.append("""
                    </div>
                </body>
                </html>
                """);

        return html.toString();
    }
}
