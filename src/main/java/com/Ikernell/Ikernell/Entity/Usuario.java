package com.Ikernell.Ikernell.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@noArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Usuario {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "idusuario" )
    private Long idusuario;

@Column (name =  "nombre" )
    private String nombre;

@Column (name =  "apellido" )
    private String apellido;

@Column (name =  "identicacion" )
    private String identificacion;

@Column (name =  "fechanacimiento" )
    private Date fechanacimiento;

@Column (name =  "direccion" )
    private String direccion;

@Column (name =  "profesion" )
    private String profesion;

@Column (name =  "especialidad" )
    private String especialidad;

@Column (name =  "estado" )
    private String estado;

@Column (name =  "foto" )
    private byte[] foto;

//relaciones
@ManyToOne
@JoinColumn(name = "idrol", referencedColumnName = "idrol")
    private Rol rol;

@OneToMany(mappedBy = "lider")
    private List<Proyecto> proyectosLiderados;

@OneToMany(mappedBy = "desarrollador")
    private List<Actividad> actividades;

@OneToMany(mappedBy = "autor")
    private List<Reporte> reportes;

@OneToMany(mappedBy = "usuario")
    private List<ErrorEntity> errores;

@OneToMany(mappedBy = "usuario")
    private List<Interrupcion> interrupciones;

}
