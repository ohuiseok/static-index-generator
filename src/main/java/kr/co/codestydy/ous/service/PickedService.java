package kr.co.codestydy.ous.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class PickedService {

    @Value("${external.picked.raw-url}")
    private String pickedUrl;

    private final RestClient restClient;

    public PickedService(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<Integer> fetchPickedProblems() {

        String md = restClient.get()
                .uri(pickedUrl)
                .retrieve()
                .body(String.class);

        List<Integer> list = new ArrayList<>();

        Pattern p = Pattern.compile("\\[(\\d+)]");
        Matcher m = p.matcher(md);

        while (m.find()) {
            list.add(Integer.parseInt(m.group(1)));
        }

        return list;
    }
}
