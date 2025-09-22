import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Empresa {
    private Long id;
    private String nombre;
    private String razonSocial;
    private int cuit;
    private String logo;
    private Set<Sucursal> sucursales = new HashSet<>();
}