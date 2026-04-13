package com.example.messagesendproducer.outbox.relay;

import com.example.messagesendproducer.common.event.EventPublisher;
import com.example.messagesendproducer.outbox.domain.OutboxEvent;
import com.example.messagesendproducer.outbox.repository.OutboxRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OutboxRelayService {

    private final OutboxRepository outboxRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final EventPublisher eventPublisher;

    @Scheduled(fixedDelay = 1000)
    @Transactional
    public void publish() {
        System.out.println("relay 실행되고있음");

        List<OutboxEvent> events = outboxRepository.findTop100ByStatus(OutboxEvent.Status.PENDING);

        for (OutboxEvent event : events) {

            System.out.println("kafka publish 발행 시도...");
            try {
                // 1. Kafka 발행
                eventPublisher.publish(
                        event.getAggregateId(), // key (e.g roomId)
                        event.getPayload()
                );

                // 2. 성공 시 상태 변경
                event.markSent();

                System.out.println("publish 성공");

            } catch (Exception e) {
                // 실패 시 그대로 두면 다음 스케줄에서 재시도됨
            }

        }
    }
}
