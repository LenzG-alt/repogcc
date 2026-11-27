package pe.edu.uls.spring_appscript.pelicula;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaService service;

    // READ
    @GetMapping
    public List<Pelicula> listarTodas() {
        return service.obtenerTodas();
    }

    // CREATE
    @PostMapping
    public Pelicula crear(@RequestBody Pelicula pelicula) {
        return service.guardar(pelicula);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizar(@PathVariable Long id, @RequestBody Pelicula detalles) {
        return service.actualizar(id, detalles)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (service.eliminar(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}