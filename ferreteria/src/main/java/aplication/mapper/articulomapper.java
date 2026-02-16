// package aplication.mapper;
// import aplication.DTOs.ArticulosDTO;
// import aplication.Entity.articulos;

// public class articulomapper {

// public static ArticulosDTO toDTO(articulos articulo) {
//     return new ArticulosDTO(
//         articulo.getId(),
//         articulo.getNombrearticulo(),
//         articulo.getPrecio(),
//         articulo.getExistencia()
//     );
// }

// public static articulos toEntity(ArticulosDTO articuloDTO) {
//     articulos articulo = new articulos();
//     articulo.setId(articuloDTO.getId());
//     articulo.setNombrearticulo(articuloDTO.getNombrearticulo());
//     articulo.setPrecio(articuloDTO.getPrecio());
//     articulo.setExistencia(articuloDTO.getExistencia());
//     return articulo;
// }


// }

package aplication.mapper;

import aplication.DTOs.ArticulosDTO;
import aplication.Entity.articulos;

public class articulomapper {

    public static ArticulosDTO toDTO(articulos articulo) {
        if (articulo == null) {
            return null;
        }
        
        ArticulosDTO dto = new ArticulosDTO();
        dto.setId(articulo.getId());
        dto.setNombrearticulo(articulo.getNombrearticulo());
        dto.setPrecio(articulo.getPrecio());
        dto.setExistencia(articulo.getExistencia());
        return dto;
        
        // O usa el constructor con parámetros si prefieres:
        // return new ArticulosDTO(
        //     articulo.getId(),
        //     articulo.getNombrearticulo(),
        //     articulo.getPrecio(),
        //     articulo.getExistencia()
        // );
    }

    public static articulos toEntity(ArticulosDTO articuloDTO) {
        if (articuloDTO == null) {
            return null;
        }
        
        articulos articulo = new articulos();
        articulo.setId(articuloDTO.getId());
        articulo.setNombrearticulo(articuloDTO.getNombrearticulo());
        articulo.setPrecio(articuloDTO.getPrecio());
        articulo.setExistencia(articuloDTO.getExistencia());
        return articulo;
    }
}