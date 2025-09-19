package com.Ikernell.Ikernell.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter


public class Actividad {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "idactividad" )
    private Long idactividad;

@Column (name =  "nombreactividad" )
    private  String nombreactividad;

@Column (name = "descripcion" )
    private String descripcion;

@Column (name = "estado" )
    private String estado;


//relaciones
@ManyToOne
@JoinColumn(name = "idetapa", referencedColumnName = "idetapa")
    private Etapa etapa;

@ManyToOne
@JoinColumn(name = "iddesarrollador", referencedColumnName = "idusuario")
    private Usuario desarrollador;
}
