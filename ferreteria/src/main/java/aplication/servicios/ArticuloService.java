package aplication.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

import aplication.DTOs.ArticulosDTO;
import aplication.repositorios.repo_articulos;

@Service
public class ArticuloService {

    @Autowired
    private repo_articulos repo;
    // instanciando el repositorio

    // metodo para obtener todos los articulos
    public List<aplication.DTOs.ArticulosDTO> obtenerArticulos() {
        return repo.findAll().stream()
                .map(aplication.mapper.articulomapper::toDTO)
                .collect(java.util.stream.Collectors.toList());

    }

    // metodo para insertar un articulo

    public aplication.DTOs.ArticulosDTO insertarArticulo_service(aplication.DTOs.ArticulosDTO articuloDTO) { // creamos objeto DTO como parametro del metodo
        aplication.Entity.articulos articuloEntity = aplication.mapper.articulomapper.toEntity(articuloDTO); // convertimos a entidad
        aplication.Entity.articulos articuloGuardado = repo.save(articuloEntity); // guardamos en la base de datos
        return aplication.mapper.articulomapper.toDTO(articuloGuardado); // retornamos ese ose objeto a DTO
    }

    public ArticulosDTO service_edit(Long id, ArticulosDTO articuloDTO) {

        java.util.Optional<aplication.Entity.articulos> articuloExistenteOpt = repo.findById(id);
        if (articuloExistenteOpt.isPresent()) {
            aplication.Entity.articulos articuloExistente = articuloExistenteOpt.get();
            articuloExistente.setNombrearticulo(articuloDTO.getNombrearticulo());
            articuloExistente.setPrecio(articuloDTO.getPrecio());
            articuloExistente.setExistencia(articuloDTO.getExistencia());
            aplication.Entity.articulos articuloActualizado = repo.save(articuloExistente);
            return aplication.mapper.articulomapper.toDTO(articuloActualizado);
        } else {
throw new RuntimeException("Artículo no encontrado con id: " + id);
        }
        
    }

    //  public ArticulosDTO deleteArticulo(Long id) {
    //     java.util.Optional<aplication.Entity.articulos> articuloExistenteOpt = repo.findById(id);
    //     if (articuloExistenteOpt.isPresent()) {
    //         aplication.Entity.articulos articuloExistente = articuloExistenteOpt.get();
    //         repo.delete(articuloExistente);
    //         return aplication.mapper.articulomapper.toDTO(articuloExistente);
    //     } else {
    //         throw new RuntimeException("Artículo no encontrado con id: " + id);
    //     }
    // }

    public String deleteArticulo(Long id) {
        java.util.Optional<aplication.Entity.articulos> articuloExistenteOpt = repo.findById(id);
        if (articuloExistenteOpt.isPresent()) {
            aplication.Entity.articulos articuloExistente = articuloExistenteOpt.get();
            repo.delete(articuloExistente);
            return "Artículo eliminado con id: " + id;
        } else {
            throw new RuntimeException("Artículo no encontrado con id: " + id);
        }
    }

    public ArticulosDTO obtenerArticuloPorId(Long id) {
        java.util.Optional<aplication.Entity.articulos> articuloExistenteOpt = repo.findById(id);
        if (articuloExistenteOpt.isPresent()) {
            aplication.Entity.articulos articuloExistente = articuloExistenteOpt.get();
            return aplication.mapper.articulomapper.toDTO(articuloExistente);
        } else {
            throw new RuntimeException("Artículo no encontrado con id: " + id);
        }
    }

}
