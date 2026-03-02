package org.o7planning.demospringbootg2.repositories;

import org.o7planning.demospringbootg2.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteRepository extends JpaRepository<Compte, String> {
}
