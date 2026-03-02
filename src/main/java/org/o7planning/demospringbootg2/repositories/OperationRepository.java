package org.o7planning.demospringbootg2.repositories;

import org.o7planning.demospringbootg2.entities.Compte;
import org.o7planning.demospringbootg2.entities.Operation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OperationRepository extends JpaRepository<Operation, Long> {
    List<Operation> findByCompte(Compte compte);
}
