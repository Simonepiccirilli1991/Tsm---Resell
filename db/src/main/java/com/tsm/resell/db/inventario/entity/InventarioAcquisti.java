package com.tsm.resell.db.inventario.entity;


import com.tsm.resell.db.inventario.util.GenereProdotto;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity(name = "inventario_acquisti")
@Data
public class InventarioAcquisti {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false,unique = true,name = "nomeAcquisto")
    private String nomeAcquisto;
    @Column(nullable = false)
    private String codiceProdotto;
    @Column(nullable = false)
    private Integer quantitaAcquistata;
    @Column(nullable = false)
    private Integer quantitaVenduta;
    @Column(nullable = false)
    private Integer quantitaDisponbile;
    @Column(nullable = false)
    private String genereProdotto;
    @Column(nullable = false)
    private String tipoProdotto;
    private Set<String> idTransazioniAcquisti;
}
