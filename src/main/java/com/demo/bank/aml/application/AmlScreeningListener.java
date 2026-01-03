package com.demo.bank.aml.application;

import com.demo.bank.events.*;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class AmlScreeningListener {

  private final KafkaTemplate<String, Object> kafka;
  private final Random random = new Random();

  public AmlScreeningListener(KafkaTemplate<String, Object> kafka) {
    this.kafka = kafka;
  }

  @KafkaListener(topics = EventTopics.PAYMENTS_EVENTS)
  public void onPaymentEvent(Object event) {

    if (event instanceof PaymentInitiatedEvent e) {

      // Simulate AML decision
      String decision = random.nextInt(10) < 8 ? "PASS" : "HOLD";

      AmlScreeningResultEvent result = new AmlScreeningResultEvent(
          "SCR-" + e.paymentId(),
          e.paymentId(),
          decision,
          decision.equals("PASS") ? "No match" : "Potential match"
      );

      kafka.send(EventTopics.AML_EVENTS, e.paymentId(), result);
    }
  }
}
