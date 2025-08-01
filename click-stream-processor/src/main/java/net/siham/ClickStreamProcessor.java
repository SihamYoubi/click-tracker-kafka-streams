package net.siham;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.*;
import org.apache.kafka.streams.kstream.*;

import java.util.Properties;

public class ClickStreamProcessor {
    public static void main(String[] args) {
        Properties props = new Properties();
        props.put(StreamsConfig.APPLICATION_ID_CONFIG, "click-stream-processor");
        props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, Serdes.StringSerde.class);
        props.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, Serdes.StringSerde.class);

        StreamsBuilder builder = new StreamsBuilder();

        // Lecture du topic "clicks" avec clés et valeurs String
        KStream<String, String> clicks = builder.stream("clicks");

        // Comptage par clé
        KTable<String, Long> clickCounts = clicks
                .groupByKey()
                .count(Materialized.as("click-counts-store"));

        // 1. Pour le topic utilisé dans le terminal
        clickCounts.toStream()
                .mapValues(value -> "click")
                .to("click-counts", Produced.with(Serdes.String(), Serdes.String()));

        // 2. Pour le topic utilisé dans l'API REST
        clickCounts.toStream()
                .mapValues(value -> Long.toString(value))
                .to("click-counts-numeric", Produced.with(Serdes.String(), Serdes.String()));


        KafkaStreams streams = new KafkaStreams(builder.build(), props);

        Runtime.getRuntime().addShutdownHook(new Thread(streams::close));

        streams.start();
    }
}
