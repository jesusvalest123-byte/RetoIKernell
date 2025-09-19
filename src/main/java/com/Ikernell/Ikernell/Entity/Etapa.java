package com.Ikernell.Ikernell.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter


public class Etapa {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "idetapa" )
    private Long idetapa;

@Column (name =  "nombreetapa" )
    private String nombreetapa;

@Column (name =  "descripcion" )
    private String descripcion;

@Column (name =  "fechainicio" )
    private Date fechainicio;

@Column (name =  "fechafinal" )
    private Date fechafinal;

//relaciones
@ManyToOne
@JoinColumn(name = "idproyecto", referencedColumnName = "idproyecto")
    private Proyecto proyecto;

@ManyToOne
@JoinColumn(name = "idlider", referencedColumnName = "idusuario")
    private Usuario lider;

@OneToMany(mappedBy = "etapa", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Actividad> actividades;
}
