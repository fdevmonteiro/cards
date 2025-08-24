package wle.cards.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import wle.cards.models.Cards;

@Repository
public interface  CardsRepository extends JpaRepository<Cards, Long>{ 

    

}
