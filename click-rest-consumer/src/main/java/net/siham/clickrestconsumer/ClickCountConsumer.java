
package net.siham.clickrestconsumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ClickCountConsumer {

    private final ClickCountService clickCountService;

    public ClickCountConsumer(ClickCountService clickCountService) {
        this.clickCountService = clickCountService;
    }

    @KafkaListener(topics = "click-counts-numeric", groupId = "click-count-rest")
    public void consume(ConsumerRecord<String, String> record) {
        String userId = record.key();
        String value = record.value();

        try {
            Long count = Long.parseLong(value.trim());
            clickCountService.updateCount(userId, count);
        } catch (NumberFormatException e) {
            System.err.println("Valeur non numérique reçue : " + value + " pour userId: " + userId);
        }
    }


}








