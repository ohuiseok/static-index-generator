package kr.co.codestydy.ous.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.nio.charset.StandardCharsets;

@Service
public class S3UploaderService {

    private final S3Client s3Client;

    @Value("${aws.s3.bucket}")
    private String bucket;

    public S3UploaderService(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public void uploadOrReplaceIndexHtml(String htmlString) {

        String key = "index.html";

        // (선택) 기존 파일 존재 여부 확인
        boolean exists = s3Client.listObjectsV2(ListObjectsV2Request.builder()
                        .bucket(bucket)
                        .prefix(key)
                        .build()
                ).contents().stream()
                .anyMatch(o -> o.key().equals(key));

        if (exists) {
            System.out.println("기존 index.html 발견 → 교체(Overwrite) 진행");
        } else {
            System.out.println("index.html 없음 → 새로 생성");
        }

        // S3는 같은 key로 PutObject하면 자동으로 교체됨
        PutObjectRequest putReq = PutObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .contentType("text/html; charset=UTF-8")
                .build();

        s3Client.putObject(
                putReq,
                RequestBody.fromBytes(htmlString.getBytes(StandardCharsets.UTF_8))
        );

        System.out.println("S3 업로드 완료: index.html 교체(또는 생성)");
    }
}
