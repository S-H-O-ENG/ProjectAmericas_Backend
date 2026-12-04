package com.betancourt.backend.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.betancourt.backend.model.Proveedor;
import com.betancourt.backend.repository.ProveedorRepository;

@Service
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorService(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    // GET: listar todos
    public List<Proveedor> listarTodos() {
        return proveedorRepository.findAll();
    }

    // POST: crear siempre con estado "Activo"
    public Proveedor crear(Proveedor datos) {
        Proveedor nuevo = new Proveedor();
        nuevo.setProveedor(datos.getProveedor().trim());
        nuevo.setTelefono(datos.getTelefono().trim());
        nuevo.setCorreo(datos.getCorreo().trim());
        nuevo.setCiudad(datos.getCiudad().trim());
        nuevo.setEstado("Activo");

        return proveedorRepository.save(nuevo);
    }

    // PATCH: modificar cualquier campo enviado (proveedor, telefono, correo, ciudad, estado)
    public Proveedor actualizarPatch(Long id, Map<String, Object> cambios) {
        Proveedor existente = proveedorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Proveedor no encontrado"));

        if (cambios.containsKey("proveedor") && cambios.get("proveedor") != null) {
            existente.setProveedor(cambios.get("proveedor").toString().trim());
        }
        if (cambios.containsKey("telefono") && cambios.get("telefono") != null) {
            existente.setTelefono(cambios.get("telefono").toString().trim());
        }
        if (cambios.containsKey("correo") && cambios.get("correo") != null) {
            existente.setCorreo(cambios.get("correo").toString().trim());
        }
        if (cambios.containsKey("ciudad") && cambios.get("ciudad") != null) {
            existente.setCiudad(cambios.get("ciudad").toString().trim());
        }
        if (cambios.containsKey("estado") && cambios.get("estado") != null) {
            existente.setEstado(cambios.get("estado").toString().trim());
        }

        return proveedorRepository.save(existente);
    }

    // DELETE: eliminar por id
    public void eliminar(Long id) {
        if (!proveedorRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Proveedor no encontrado");
        }
        proveedorRepository.deleteById(id);
    }
}