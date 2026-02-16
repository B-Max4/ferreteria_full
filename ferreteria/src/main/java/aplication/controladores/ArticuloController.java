package aplication.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//import aplication.repositorios.repo_articulos;
import aplication.servicios.ArticuloService;

import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

import aplication.DTOs.ArticulosDTO;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.CrossOrigin;



@RestController
@RequestMapping("/api/lista")
@CrossOrigin(origins  = "http://localhost:4200")

public class ArticuloController {
    @Autowired
    private ArticuloService articuloservice;

    @GetMapping
    public List<ArticulosDTO> obtenerArticulos() {

        return articuloservice.obtenerArticulos();

    }

    @GetMapping("/{id}")
    public ArticulosDTO obtenerArticuloPorId(@PathVariable Long id) {
        return articuloservice.obtenerArticuloPorId(id);
    }

    @PostMapping
    public ArticulosDTO insertarArticulo(@RequestBody ArticulosDTO articuloDTO) {
        return articuloservice.insertarArticulo_service(articuloDTO);
    }

    @PutMapping("/{id}")
    public ArticulosDTO editarArticulo(@PathVariable Long id, @RequestBody ArticulosDTO articuloDTO) {
        return articuloservice.service_edit(id, articuloDTO);
    }

    @DeleteMapping("/{id}")
    public String eliminarArticulo(@PathVariable Long id) {
        return articuloservice.deleteArticulo(id);
    }

}
