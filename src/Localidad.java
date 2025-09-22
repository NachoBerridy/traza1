import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Localidad {
    private String nombre;
    private Provincia provincia;
}