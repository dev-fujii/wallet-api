# wallet-api

残高と送金の Web API。Java / Spring Boot の学習用ポートフォリオです。

**作成中:** 開発環境とデータ設計まで。API はこれから作ります。

## 技術

Java 25 / Spring Boot / PostgreSQL / Flyway / Docker Compose / Testcontainers

## 動かし方

JDK 25 と Docker Desktop が必要です。`.env.example` を `.env` にコピーして値を入れます。

```sh
docker compose up -d
./mvnw spring-boot:run   # 起動
./mvnw test              # テスト
```

Windows は `./mvnw` を `.\mvnw.cmd` に置き換えます。

## 資料

- [データ設計](docs/データ設計.md)
