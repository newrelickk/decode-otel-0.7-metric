# decode-otel-0.7-metric

OpenTelemetry 0.7形式のバイナリをデコードして、標準出力に出力する単純なプログラムです。


## 参照
[How to parse OpenTelemetry 0.7.0 messages](https://docs.aws.amazon.com/AmazonCloudWatch/latest/monitoring/CloudWatch-metric-streams-formats-opentelemetry-parse.html)

##  環境
ビルドにははmavenを使っています。mavenがインストールされていない場合は[mavenのサイト](https://maven.apache.org/install.html)を参照の上、インストールしてください。

Java 19の環境で動作確認しています。

## ビルドコマンド
```bash 
mvn clean install
```

## 実行方法
ビルド後、以下のようなコマンドでデコード結果を標準出力に出力します。
```bash
java -jar ./target/otel-decoder-1.0-SNAPSHOT.jar <ファイル名>
```