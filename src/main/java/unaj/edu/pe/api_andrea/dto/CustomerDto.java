package unaj.edu.pe.api_andrea.dto;

import lombok.Data;

@Data
public class CustomerDto {
    private Long id;
    private String nombre;
    private String apellido;
    private Integer edad;
    private String correo;
    private String celular;
}