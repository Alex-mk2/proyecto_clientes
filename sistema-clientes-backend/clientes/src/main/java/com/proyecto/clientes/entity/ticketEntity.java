package com.proyecto.clientes.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tickets")
public class ticketEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ticket")
    private Long id_ticket;
    private Long id_usuario;
    private Long id_cliente;
    private String asunto;
    private String descripcion;
    private String estado;
    private String prioridad;

    @Column(name = "fecha_creacion", updatable = false)
    private Date fecha_creacion;

    @Column(name = "fecha_cierre", updatable = false)
    private Date fecha_cierre;

    @ManyToOne
    @JoinColumn(name = "id_usuario", insertable = false, updatable = false)
    private usuarioEntity usuario;

    @ManyToOne
    @JoinColumn(name = "id_cliente", insertable = false, updatable = false)
    private clienteEntity cliente;

}
