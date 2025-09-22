import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Domicilio {
    private String calle;
    private int numero;
    private int cp;
    private Localidad localidad;
}