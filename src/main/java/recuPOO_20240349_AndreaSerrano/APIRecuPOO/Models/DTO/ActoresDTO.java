package recuPOO_20240349_AndreaSerrano.APIRecuPOO.Models.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@EqualsAndHashCode
@Getter
@Setter
@ToString
public class ActoresDTO {

    private Long id;

    @NotBlank
    private String nombre;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "YYYY-MM-DD")
    private LocalDate fecha_nacimiento;

    @NotBlank(message = "Agrege una nacionalidad valida")
    private String nacionalidad;

    @NotNull(message = "No insertar valores nulos")
    private Long premios_oscar;

    @NotBlank
    private String sitio_web;


}
