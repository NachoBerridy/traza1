import java.util.*;

public class RepositorioEmpresa {
    private final Map<Long, Empresa> empresas = new HashMap<>();

    public void agregar(Empresa empresa) {
        empresas.put(empresa.getId(), empresa);
    }

    public Collection<Empresa> listarTodas() {
        return empresas.values();
    }

    public Empresa buscarPorId(Long id) {
        return empresas.get(id);
    }

    public Empresa buscarPorNombre(String nombre) {
        return empresas.values().stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombre))
                .findFirst().orElse(null);
    }

    public void actualizarEmpresa(Long id, Empresa nuevaEmpresa) {
        empresas.put(id, nuevaEmpresa);
    }

    public void eliminarEmpresa(Long id) {
        empresas.remove(id);
    }
}
