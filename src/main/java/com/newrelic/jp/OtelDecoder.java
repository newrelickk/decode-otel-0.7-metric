package com.newrelic.jp;

import io.opentelemetry.proto.collector.metrics.v1.ExportMetricsServiceRequest;
import java.io.*;


public class OtelDecoder {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("引数でデコード元のファイルを指定してください。");
            return;
        }
        String fileName = args[0];

        try (FileInputStream fis = new FileInputStream(fileName)) {
            printOTelMetric(fis);
        } catch (FileNotFoundException e) {
            System.err.println("引数で指定されたファイルが見つかりませんでした。");
            return;
        } catch (IOException e) {
            System.err.println("ファイルのオープンあるいはデコードに失敗しました。Otel0.7形式のMetricのファイルかを確認してください。");
            throw new RuntimeException(e);
        }

    }

    public static void printOTelMetric(InputStream inputStream) throws IOException {

        ExportMetricsServiceRequest request;
        /* A Kinesis record can contain multiple `ExportMetricsServiceRequest`
           records, each of them starting with a header with an
           UnsignedVarInt32 indicating the record length in bytes:
            ------ --------------------------- ------ -----------------------
           |UINT32|ExportMetricsServiceRequest|UINT32|ExportMetricsService...
            ------ --------------------------- ------ -----------------------
         */
        while ((request = ExportMetricsServiceRequest.parseDelimitedFrom(inputStream)) != null) {
            // Do whatever we want with the parsed message
            System.out.println(request.toString());
        }

    }
}
