package ma.formation.jms.kafkabroker.controller;

import ma.formation.jms.kafkabroker.model.Commande;
import ma.formation.jms.kafkabroker.producer.CommandeProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/commandes")
public class CommandeController {

    private final CommandeProducer producer;

    public CommandeController(CommandeProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public ResponseEntity<String> creerCommande(
            @RequestBody Commande commande) {

        producer.envoyerCommande(commande);

        return ResponseEntity.accepted()
                .body("Commande acceptee : " + commande.getId());
    }
}
