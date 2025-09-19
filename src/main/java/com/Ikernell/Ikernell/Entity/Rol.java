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

public class Rol {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "idrol" )
    private Long idrol;

@Column (name =  "nombrerol" )
    private String nombrerol;


}
