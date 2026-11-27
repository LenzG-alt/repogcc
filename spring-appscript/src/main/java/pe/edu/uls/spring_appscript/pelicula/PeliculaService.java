package pe.edu.uls.spring_appscript.pelicula;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PeliculaService {

    @Autowired
    private PeliculaRepository repository;

    // READ: Listar todas
    public List<Pelicula> obtenerTodas() {
        return repository.findAll();
    }

    // READ: Buscar por ID (útil para validaciones)
    public Optional<Pelicula> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    // CREATE: Guardar nueva película
    public Pelicula guardar(Pelicula pelicula) {
        return repository.save(pelicula);
    }

    // UPDATE: Actualizar película existente
    public Optional<Pelicula> actualizar(Long id, Pelicula detalles) {
        return repository.findById(id).map(pelicula -> {
            pelicula.setTitulo(detalles.getTitulo());
            pelicula.setDirector(detalles.getDirector());
            pelicula.setAnioLanzamiento(detalles.getAnioLanzamiento());
            return repository.save(pelicula);
        });
    }

    // DELETE: Eliminar película por ID
    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}