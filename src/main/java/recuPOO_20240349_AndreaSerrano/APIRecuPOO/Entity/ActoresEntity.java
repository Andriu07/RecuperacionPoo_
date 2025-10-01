package recuPOO_20240349_AndreaSerrano.APIRecuPOO.Entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "ACTORES")
@EqualsAndHashCode
@ToString
public class ActoresEntity {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_actores")
    @SequenceGenerator(name = "seq_actores", sequenceName = "seq_actores", allocationSize = 1)
    private Long id;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "FECHA_NACIMIENTO")
    private LocalDate fecha_nacimiento;

    @Column(name = "NACIONALIDAD")
    private String nacionalidad;

    @Column(name = "PREMIOS_OSCAR")
    private Long premios_oscar;

    @Column(name = "SITIO_WEB")
    private String sitio_web;
}