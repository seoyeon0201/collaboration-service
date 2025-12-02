# Collaboration Service (MSA)

🖥 학생들의 팀프로젝트 참여도 향상 및 기여도 시각화 제공을 위한 k8s 클라우드 환경에서의 협업 관리 마이크로서비스


<img width="1000" alt="대표 화면" src="https://github.com/SSUGraduationWork/msa/assets/72440759/9df5471b-c45e-4a59-a688-4b26f37665e8">

## 프로젝트 소개
대학교 팀 프로젝트에서는 학점에 대한 중요도나 프로젝트 결과물에 대한 기대치가 개인별로 다르기 때문에 학생들의 참여도와 노력의 정도가 다른 경우가 많습니다. 하지만 일반적으로 팀 프로젝트에서 평가자인 교수님은 각 팀의 팀 프로젝트가 제대로 이루어졌는지, 팀원들의 기여도가 어떻게 되는지 등을 알 수 없고 최종 결과물만 보고 평가할 수밖에 없기 때문에 공정한 평가가 불가능한 환경이라고 생각했습니다. 

이에 저희는 팀 프로젝트 평가 방식의 한계를 극복하고, 팀 프로젝트를 최대한 공정하고 효과적으로 진행할 수 있게 도와주는 ‘Co-Work’ 웹 서비스를 개발하게 되었습니다. ‘Co-Work’는 학생들의 팀 프로젝트 과정을 투명하게 공개하고, 개인별 기여도를 자동으로 측정해주기 때문에 동료 평가 방식에 비해 신뢰도가 높습니다. 저희의 웹 서비스를 이용한다면, 팀 프로젝트에서 발생하는 기여도 불균형에 따른 학생들의 손해를 최소화하고 학생들의 참여도를 향상시킬 수 있을 것입니다. 또한 교수님께서 팀 프로젝트를 평가하실 때 저희의 웹이 좋은 지표가 될 것입니다.

### 주요 기능
1️⃣ 자동 기여도 측정 및 팀원 전체 기여도 그래프 제공

2️⃣ 팀 프로젝트를 효과적으로 진행할 수 있는 워크스페이스

3️⃣ 사용자가 진행하는 프로젝트 전체 관리


## 개발 환경 구성도
<img width="700" alt="개발 환경 구성도" src="https://github.com/SSUGraduationWork/msa/assets/72440759/9dd64d49-6475-4077-87f1-831db099f0fb">

## 아키텍처
### Service
<img src="https://img.shields.io/badge/java-007396?style=for-the-badge&logo=OpenJDK&logoColor=white"> <img src="https://img.shields.io/badge/springboot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white">

`config-service`
`discovery-service`
`apigateway-service`
`board-service`
`calendar-service`
`user-service`
`dashboard-service`

<img src="https://img.shields.io/badge/Node.js-339933?style=for-the-badge&logo=Node.js&logoColor=white">

`work-service`
`chat-service`


<img width="700" alt="개발 환경 구성도" src="https://github.com/SSUGraduationWork/msa/assets/72440759/fff07cdc-29c5-4f14-978b-6415349717cf">


## 서비스 화면
|대시보드|작업|파일|
|----|----|----|
|<img width="1470" alt="대시보드1" src="https://github.com/SSUGraduationWork/msa/assets/72440759/d52ecacd-b841-4b88-a6ee-bd054689b4c7">|<img width="1470" alt="작업" src="https://github.com/SSUGraduationWork/msa/assets/72440759/2cc3d3ae-4301-47d9-a708-57a97aab08f6">|<img width="1470" alt="파일" src="https://github.com/SSUGraduationWork/msa/assets/72440759/48405dc9-dda9-4223-9206-7fc253c73b58">|

|캘린더|채팅|기여도|
|----|----|----|
|<img width="1470" alt="캘린더" src="https://github.com/SSUGraduationWork/collaborativemanagement/assets/125520029/67706a37-d8db-4478-aab0-4c9e91b2ca97">|<img width="1470" alt="채팅" src="https://github.com/SSUGraduationWork/msa/assets/72440759/2ae0e8a3-aa9e-4d3c-8dc7-b47764c8f6c3">|<img width="1470" alt="기여도" src="https://github.com/SSUGraduationWork/msa/assets/72440759/7a88efc8-ca6d-442a-91af-0db8b4678ded">|

## 서비스 시연 영상 링크

https://www.youtube.com/watch?si=UdfZwZ0xIkbpjR2g&v=o8WF0kYFea4&feature=youtu.be


## 프로젝트 구조

```
collaboration-service/
├── backend/              # 백엔드 마이크로서비스
│   ├── discovery-service/      # Eureka 서버 (서비스 디스커버리)
│   ├── config-service/         # Config 서버 (중앙 설정 관리)
│   ├── apigateway-service/     # API Gateway (라우팅 및 게이트웨이)
│   ├── user-service/           # 사용자 서비스
│   ├── board-service/          # 게시판 서비스
│   ├── calendar-service/       # 캘린더 서비스
│   ├── dashboard-service/      # 대시보드 서비스
│   ├── work-service/          # 작업 서비스 (Node.js)
│   └── chat-service/          # 채팅 서비스 (Node.js)
├── frontend/            # 프론트엔드 (Vue.js)
└── infra/               # 인프라 설정 파일
```

## 빠른 시작 (Docker 사용)

### 사전 요구사항

- Docker Desktop 설치 (또는 Docker Engine + Docker Compose)
- 최소 8GB RAM 권장
- 최소 20GB 디스크 공간

### 실행 방법

#### 1. 모든 서비스 빌드 및 실행

```bash
# 프로젝트 루트 디렉토리에서 실행
docker-compose up --build -d
```

#### 2. 서비스 상태 확인

```bash
# 모든 컨테이너 상태 확인
docker-compose ps

# 로그 확인
docker-compose logs -f
```

#### 3. 서비스 접속

- **Eureka Dashboard**: http://localhost:8761
- **RabbitMQ Management**: http://localhost:15672 (guest/guest)
- **API Gateway**: http://localhost:8001
- **Frontend**: http://localhost:8080

#### 4. 서비스 중지

```bash
# 서비스 중지
docker-compose down

# 서비스 중지 및 볼륨 삭제
docker-compose down -v
```

### 상세한 Docker 실행 가이드

자세한 Docker 실행 방법과 문제 해결은 [DOCKER_GUIDE.md](./DOCKER_GUIDE.md)를 참고하세요.

## 로컬 개발 환경 설정 (Docker 없이)

### 사전 요구사항

- **Java**: JDK 17 이상
- **Node.js**: 16.x 이상
- **MySQL**: 8.0 이상
- **MongoDB**: 7.0 이상 (chat-service용)
- **RabbitMQ**: 3.x 이상 (Config Server의 Spring Cloud Bus 사용)
- **Gradle**: 프로젝트에 포함된 Gradle Wrapper 사용

### 설정 방법

#### 1. 데이터베이스 설정

MySQL 데이터베이스를 생성하고 각 서비스에 맞는 데이터베이스를 준비합니다.

```sql
CREATE DATABASE user_db;
CREATE DATABASE board_db;
CREATE DATABASE calendar_db;
CREATE DATABASE dashboard_db;
CREATE DATABASE work_db;
```

MongoDB는 자동으로 `Cowork` 데이터베이스를 생성합니다.

#### 2. RabbitMQ 설정

RabbitMQ를 설치하고 실행합니다.

```bash
# macOS
brew install rabbitmq
brew services start rabbitmq

# 또는 Docker 사용
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
```

#### 3. Config Server 설정

Config Server는 GitHub 저장소에서 설정을 가져옵니다. 
`backend/config-service/src/main/resources/application.yml` 파일에서 Git 저장소 정보를 확인하고 필요시 수정합니다.

**주의**: Config Server의 SSH 키 설정이 필요할 수 있습니다. 
GitHub 저장소에 접근할 수 있는 SSH 키를 설정하거나, HTTPS 방식으로 변경해야 합니다.

#### 4. 서비스 실행 순서

**중요**: 서비스는 다음 순서로 실행해야 합니다.

##### 1단계: Discovery Service (Eureka Server) 실행

```bash
cd backend/discovery-service
./gradlew bootRun
```

Eureka 대시보드: http://localhost:8761

##### 2단계: Config Service 실행

```bash
cd backend/config-service
./gradlew bootRun
```

Config Server: http://localhost:8888

##### 3단계: API Gateway 실행

```bash
cd backend/apigateway-service
./gradlew bootRun
```

API Gateway: http://localhost:8001

##### 4단계: 마이크로서비스 실행

각 서비스를 별도의 터미널에서 실행합니다:

```bash
# User Service
cd backend/user-service
./gradlew bootRun

# Board Service
cd backend/board-service
./gradlew bootRun

# Calendar Service
cd backend/calendar-service
./gradlew bootRun

# Dashboard Service
cd backend/dashboard-service
./gradlew bootRun
```

##### 5단계: Node.js 서비스 실행

```bash
# Work Service
cd backend/work-service
npm install
npm start

# Chat Service
cd backend/chat-service
npm install
npm start
```

##### 6단계: Frontend 실행

```bash
cd frontend
npm install
npm run serve
```

Frontend: http://localhost:8080 (기본 포트)

## 서비스 포트 정보

| 서비스 | 포트 | 설명 |
|--------|------|------|
| MySQL | 3306 | 데이터베이스 |
| MongoDB | 27017 | 채팅 서비스 데이터베이스 |
| RabbitMQ | 5672, 15672 | 메시지 브로커 |
| Discovery Service | 8761 | Eureka Server |
| Config Service | 8888 | Config Server |
| API Gateway | 8001 | API Gateway |
| User Service | 5001 | 사용자 서비스 |
| Board Service | 5002 | 게시판 서비스 |
| Calendar Service | 5003 | 캘린더 서비스 |
| Dashboard Service | 5004 | 대시보드 서비스 |
| Work Service | 3000 | 작업 서비스 (Node.js) |
| Chat Service | 3001 | 채팅 서비스 (Node.js) |
| Frontend | 8080 | Vue.js 프론트엔드 |

## API Gateway 라우팅

API Gateway를 통해 각 서비스에 접근할 수 있습니다:

- `http://localhost:8001/user-service/**` → User Service
- `http://localhost:8001/board-service/**` → Board Service
- `http://localhost:8001/calendar-service/**` → Calendar Service
- `http://localhost:8001/dashboard-service/**` → Dashboard Service

## 환경 변수 설정

각 서비스의 `application.yml` 또는 `bootstrap.yml` 파일에서 다음 설정을 확인하고 필요시 수정합니다:

- **데이터베이스 연결 정보**: 각 서비스의 `application.yml`에서 데이터베이스 URL, 사용자명, 비밀번호 설정
- **Eureka Server 주소**: `http://localhost:8761/eureka`
- **Config Server 주소**: `http://localhost:8888`
- **RabbitMQ 연결 정보**: `127.0.0.1:5672` (기본값)

## Docker를 사용한 실행

프로젝트 루트의 `docker-compose.yml` 파일을 사용하여 모든 서비스를 한 번에 실행할 수 있습니다.

```bash
# 모든 서비스 빌드 및 시작
docker-compose up --build -d

# 로그 확인
docker-compose logs -f

# 서비스 중지
docker-compose down
```

자세한 내용은 [DOCKER_GUIDE.md](./DOCKER_GUIDE.md)를 참고하세요.

## 문제 해결

### Config Server 연결 실패

- Config Server의 Git 저장소 접근 권한 확인
- SSH 키 설정 또는 HTTPS 방식으로 변경
- `bootstrap.yml`에서 Config Server URI 확인

### Eureka에 서비스가 등록되지 않음

- Discovery Service가 먼저 실행되었는지 확인
- 각 서비스의 `application.yml`에서 Eureka Server 주소 확인
- 네트워크 연결 확인

### 데이터베이스 연결 실패

- MySQL/MongoDB 서버가 실행 중인지 확인
- 데이터베이스가 생성되었는지 확인
- `application.yml`에서 데이터베이스 연결 정보 확인

### Docker 관련 문제

- [DOCKER_GUIDE.md](./DOCKER_GUIDE.md)의 문제 해결 섹션 참고
- 로그 확인: `docker-compose logs [서비스명]`

## 개발 참고사항

### 백엔드 서비스 (Spring Boot)

- Java 17 사용
- Spring Boot 3.1.4
- Spring Cloud 2022.0.4
- Gradle 빌드 도구 사용

### 프론트엔드 (Vue.js)

- Vue 3
- Vue Router
- Vuex (상태 관리)
- Axios (HTTP 클라이언트)

### Node.js 서비스

- Express.js 프레임워크
- Eureka Client를 통한 서비스 등록 (work-service)
- MySQL/MongoDB 데이터베이스 사용

## 참고 자료

- [Spring Cloud 공식 문서](https://spring.io/projects/spring-cloud)
- [Spring Cloud Eureka](https://spring.io/projects/spring-cloud-netflix)
- [Spring Cloud Gateway](https://spring.io/projects/spring-cloud-gateway)
- [Spring Cloud Config](https://spring.io/projects/spring-cloud-config)
- [Docker Compose 공식 문서](https://docs.docker.com/compose/)

## 라이선스

이 프로젝트는 원본 GitHub 저장소의 라이선스를 따릅니다.
