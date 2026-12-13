# wallet-api（AI への指示）

## 確かめ方
- コードを変えたら、差分を見せる前に `./mvnw test` を通す。Windows のコマンドプロンプトでは `mvnw.cmd test`。
- テストは PostgreSQL を Testcontainers で立てるので、先に Docker Desktop を起動しておく。止まっていると全件落ちる。
- コンパイルだけなら `./mvnw -q -DskipTests compile`（Docker は要らない）。
- 落ちたまま報告するときは、落ちたテストの名前と原因を書く。
