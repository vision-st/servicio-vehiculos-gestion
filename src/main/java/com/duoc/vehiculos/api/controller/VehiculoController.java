package com.duoc.vehiculos.api.controller;

import com.duoc.vehiculos.api.model.Vehiculo;
import com.duoc.vehiculos.api.repository.VehiculoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculoRepository repository;

    @GetMapping // GET api/vehiculos [cite: 151]
    public List<Vehiculo> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}") // GET api/vehiculos/{id} [cite: 156]
    public ResponseEntity<Vehiculo> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping // POST api/vehiculos [cite: 161]
    public ResponseEntity<Vehiculo> create(@Valid @RequestBody Vehiculo vehiculo) {
        return new ResponseEntity<>(repository.save(vehiculo), HttpStatus.CREATED);
    }

    @PutMapping("/{id}") // PUT api/vehiculos/{id} [cite: 182]
    public ResponseEntity<Vehiculo> update(@PathVariable Long id, @Valid @RequestBody Vehiculo details) {
        return repository.findById(id).map(v -> {
            v.setMarca(details.getMarca());
            v.setModelo(details.getModelo());
            v.setAnio(details.getAnio());
            return ResponseEntity.ok(repository.save(v));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}") // DELETE api/vehiculos/{id} [cite: 192]
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.ok().build(); // Status 200 [cite: 194]
        }
        return ResponseEntity.notFound().build(); // Status 404 [cite: 195]
    }

    @GetMapping("/marca/{marca}") // Búsqueda personalizada [cite: 177]
    public List<Vehiculo> getByMarca(@PathVariable String marca) {
        return repository.findByMarcaIgnoreCase(marca);
    }
}