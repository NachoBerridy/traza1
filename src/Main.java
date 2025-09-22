import java.time.LocalTime;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        RepositorioEmpresa repo = new RepositorioEmpresa();

        // Crear país
        Pais argentina = new Pais("Argentina");

        // Provincias
        Provincia bsAs = new Provincia("Buenos Aires", argentina);
        Provincia cordoba = new Provincia("Córdoba", argentina);

        // Localidades
        Localidad caba = new Localidad("CABA", bsAs);
        Localidad laPlata = new Localidad("La Plata", bsAs);
        Localidad cordobaCapital = new Localidad("Córdoba Capital", cordoba);
        Localidad villaCarlosPaz = new Localidad("Villa Carlos Paz", cordoba);

        // Domicilios
        Domicilio domicilioCaba = new Domicilio("Calle 1", 100, 1000, caba);
        Domicilio domicilioLaPlata = new Domicilio("Calle 2", 200, 1900, laPlata);
        Domicilio domicilioCordoba = new Domicilio("Calle 3", 300, 5000, cordobaCapital);
        Domicilio domicilioCarlosPaz = new Domicilio("Calle 4", 400, 5152, villaCarlosPaz);

        // Sucursales
        Sucursal sucursal1 = new Sucursal("Sucursal CABA", LocalTime.of(9, 0), LocalTime.of(18, 0), true, domicilioCaba);
        Sucursal sucursal2 = new Sucursal("Sucursal La Plata", LocalTime.of(9, 0), LocalTime.of(18, 0), false, domicilioLaPlata);
        Sucursal sucursal3 = new Sucursal("Sucursal Córdoba", LocalTime.of(9, 0), LocalTime.of(18, 0), true, domicilioCordoba);
        Sucursal sucursal4 = new Sucursal("Sucursal Carlos Paz", LocalTime.of(9, 0), LocalTime.of(18, 0), false, domicilioCarlosPaz);

        // Empresas
        Empresa empresa1 = new Empresa(1L, "Empresa Uno", "Razón Social 1", 123456789, "logo1.png", Set.of(sucursal1, sucursal2));
        Empresa empresa2 = new Empresa(2L, "Empresa Dos", "Razón Social 2", 987654321, "logo2.png", Set.of(sucursal3, sucursal4));

        // Guardar en HashMap
        repo.agregar(empresa1);
        repo.agregar(empresa2);

        // Mostrar todas las empresas
        System.out.println("Listado de Empresas:");
        repo.listarTodas().forEach(System.out::println);

        // Buscar por ID
        System.out.println("\nBuscar empresa por ID (1):");
        System.out.println(repo.buscarPorId(1L));

        // Buscar por nombre
        System.out.println("\nBuscar empresa por nombre (Empresa Dos):");
        System.out.println(repo.buscarPorNombre("Empresa Dos"));

        // Actualizar CUIT de empresa 1
        Empresa empresaActualizada = repo.buscarPorId(1L);
        empresaActualizada.setCuit(111222333);
        repo.actualizarEmpresa(1L, empresaActualizada);
        System.out.println("\nEmpresa actualizada (CUIT modificado):");
        System.out.println(repo.buscarPorId(1L));

        // Eliminar empresa 2
        repo.eliminarEmpresa(2L);
        System.out.println("\nEmpresa con ID 2 eliminada. Listado actualizado:");
        repo.listarTodas().forEach(System.out::println);
    }
}
