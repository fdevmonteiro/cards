package wle.cards.models;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Entity
@AllArgsConstructor
public class Cards {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)

   @Getter Long Id;
   @Getter @Setter String title;
   @Getter @Setter String descrição;
   @Getter @Setter LocalDateTime datacriacao;
   @Getter @Setter String usuarios;
   @Getter @Setter  String prioridade;

}
