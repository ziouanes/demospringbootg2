package org.o7planning.demospringbootg2.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Operation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codeOperation;
    private Date dateOperation;
    private String typeOperation;
    private double montant;

    @ManyToOne
    @JoinColumn(name = "numCompte")
    private Compte compte;


}
