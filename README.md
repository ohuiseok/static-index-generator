
# 🚀 Automated Index Page Generator

**Serverless + ECS 기반 정적 페이지 자동 생성 파이프라인**

---

## 📌 프로젝트 소개

이 프로젝트는 **매일 새벽 최신 데이터를 기반으로 `index.html`을 자동 생성하고,
S3 + CloudFront를 통해 정적 페이지로 배포하는 시스템**입니다.

Spring Boot의 데이터 처리·비즈니스 로직 강점을 활용하면서도,
ECS를 **필요한 시간에만 기동**하도록 설계하여
**비용 효율성과 운영 안정성을 동시에 확보**하는 것을 목표로 했습니다.

---

## 🎯 기획 배경 (Why)

정적 사이트를 운영하면서 다음과 같은 문제를 해결하고자 했습니다.

* ❓ 정적 사이트지만 데이터는 **주기적으로 갱신**되어야 함
* ❓ 이를 위해 서버를 **항상 켜두는 것은 비용 낭비**
* ❓ Lambda에 Spring Boot를 직접 올리기엔 **콜드 스타트 및 메모리 오버헤드 문제**

➡ **“Spring은 Spring이 잘 도는 환경에서,
인프라는 필요한 순간에만 켜자”** 라는 방향으로 설계했습니다.

---

## 🏗 아키텍처 개요

```
EventBridge (매일 새벽 3시)
        ↓
Lambda (ECS RunTask 트리거)
        ↓
ECS Fargate Task (Spring Boot)
        ↓
/internal/generate-index 실행
        ↓
데이터 수집 & HTML 렌더링
        ↓
S3 index.html 업로드
        ↓
CloudFront 캐시 무효화
        ↓
ECS Task 종료
```

---

## ⚙️ 기술 스택

### Backend

* Java 17
* Spring Boot

### Cloud / Infra

* AWS ECS (Fargate)
* AWS Lambda
* AWS EventBridge
* AWS S3
* AWS CloudFront
* AWS IAM
* CloudWatch Logs

### DevOps

* Docker
* Amazon ECR

---

## 🧠 핵심 설계 포인트

### 1️⃣ Spring Boot를 Lambda에 올리지 않은 이유

* Lambda + Spring은 콜드 스타트, 메모리 사용량 문제 존재
* 정적 파일 생성이라는 작업에는 과도한 오버헤드

➡ **Spring은 ECS에서 안정적으로 실행**

---

### 2️⃣ ECS를 “항상 켜두지 않는” 구조

* EventBridge + Lambda로 **하루 한 번만 Task 실행**
* index.html 생성 후 즉시 종료
* 서버 상시 운영 비용 제거

➡ **Serverless 철학에 맞춘 ECS 사용**

---

### 3️⃣ 역할 분리 명확화

| 구성요소         | 역할               |
| ------------ | ---------------- |
| EventBridge  | 실행 시간 제어         |
| Lambda       | ECS 실행 트리거       |
| ECS (Spring) | 데이터 처리 & HTML 생성 |
| S3           | 정적 파일 저장         |
| CloudFront   | 사용자 트래픽 처리       |

➡ 장애 발생 시 원인 추적이 쉬운 구조

---

### 4️⃣ 정적 배포에 최적화

* 결과물은 항상 `index.html`
* CloudFront Invalidation으로 즉시 반영
* 사용자 트래픽과 생성 로직 완전 분리

---

## 🔌 주요 기능

### `GET /problems/export/html`

* 데이터 수집
* HTML 템플릿 렌더링
* `index.html` 생성
* S3 업로드
* CloudFront 캐시 무효화

> 내부 전용 API로 외부 노출 없음

---

## 📂 프로젝트 구조

```
├──src
    ├─main
    │  ├─java
    │  │  └─kr
    │  │      └─co
    │  │          └─codestydy
    │  │              └─ous
    │  │                  ├─config
    │  │                  ├─controller
    │  │                  ├─dto
    │  │                  ├─parser
    │  │                  └─service
    │  └─resources
    │      ├─static
    │      └─templates
    └─test
        └─java
            └─kr
                └─co
                    └─codestydy
                        └─ous
```

---

## 📊 로그 & 운영 관점

* Lambda 로그: `/aws/lambda/trigger-index-generator`
* ECS 로그: `/ecs/index-generator`

➡ **실행 → 실패 → 원인 분석 흐름이 명확**

---

## 💰 비용 효율성

* ECS Fargate: 하루 수 분 실행
* Lambda / EventBridge: 거의 무료
* S3 / CloudFront: 정적 파일 기준 저비용

➡ **월 수백 원 수준**

---

## 🧪 배운 점

* Serverless 환경에서 **Spring Boot를 효율적으로 활용하는 방법**
* ECS를 “항상 켜두는 서버”가 아닌 **On-demand 실행 환경으로 설계**
* 정적 사이트와 동적 데이터 파이프라인을 분리한 아키텍처 설계
* AWS 서비스 간 역할 분리의 중요성
