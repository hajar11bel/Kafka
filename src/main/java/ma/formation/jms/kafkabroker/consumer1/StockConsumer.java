package ma.formation.jms.kafkabroker.consumer1;

import ma.formation.jms.kafkabroker.model.Commande;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class StockConsumer {

    private static final Logger log =
            LoggerFactory.getLogger(StockConsumer.class);

    @KafkaListener(topics = "commandes", groupId = "stock-group")
    public void recevoir(Commande commande) {
        log.info("[STOCK 1] Commande traitee : {}", commande);
    }
}
