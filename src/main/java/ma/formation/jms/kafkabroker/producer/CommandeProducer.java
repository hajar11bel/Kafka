package ma.formation.jms.kafkabroker.producer;

import ma.formation.jms.kafkabroker.model.Commande;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CommandeProducer {

    private static final Logger log =
            LoggerFactory.getLogger(CommandeProducer.class);

    private final KafkaTemplate<String, Commande> kafkaTemplate;

    public CommandeProducer(
            KafkaTemplate<String, Commande> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void envoyerCommande(Commande commande) {

        kafkaTemplate.send("commandes", commande.getId(), commande)
                .whenComplete((result, error) -> {
                    if (error != null) {
                        log.error("Echec de publication", error);
                    } else {
                        log.info("[PRODUCER] Commande envoyee : {} | Partition : {} | Offset : {}",
                                commande,
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
    }
}
