package ma.formation.jms.kafkabroker.mailconsumer;

import ma.formation.jms.kafkabroker.model.Commande;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MailConsumer {

    private static final Logger log =
            LoggerFactory.getLogger(MailConsumer.class);

    @KafkaListener(topics = "commandes", groupId = "mail-group")
    public void recevoir(Commande commande) {
        log.info("[MAIL] Notification simulee pour : {}", commande);
    }
}
