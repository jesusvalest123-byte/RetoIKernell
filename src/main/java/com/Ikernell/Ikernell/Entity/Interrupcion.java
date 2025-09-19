package com.Ikernell.Ikernell.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.antlr.v4.runtime.misc.Interval;

import java.util.Date;


@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Interrupcion {

@Id
@GeneratedValue (strategy = GenerationType.IDENTITY)
@Column(name = "idinterrupcion")
    private Long idinterrupcion;

@Column (name = "tipointerrupcion")
    private String tipointerrupcion;

@Column (name = "descripcion")
    private String descripcion;

@Column (name = "fecha")
    private Date fecha;

@Column (name = "duracion")
    private Interval duracion;


}
