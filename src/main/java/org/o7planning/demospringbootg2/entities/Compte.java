package org.o7planning.demospringbootg2.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Compte {
    @Id
    private String numCompte;
    private Date dateCreation;
    private double solde;

    @ManyToOne
    @JoinColumn(name = "codeClient")
    private Client client;

    @OneToMany(mappedBy = "compte", fetch = FetchType.LAZY)
    private Collection<Operation> operations;
}
