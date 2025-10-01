package recuPOO_20240349_AndreaSerrano.APIRecuPOO.Service;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import recuPOO_20240349_AndreaSerrano.APIRecuPOO.Entity.ActoresEntity;
import recuPOO_20240349_AndreaSerrano.APIRecuPOO.Exceptions.ExceptionActorNotFound;
import recuPOO_20240349_AndreaSerrano.APIRecuPOO.Exceptions.ExceptionActorNotRegister;
import recuPOO_20240349_AndreaSerrano.APIRecuPOO.Models.DTO.ActoresDTO;
import recuPOO_20240349_AndreaSerrano.APIRecuPOO.Repository.RepositoryActores;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ActoresService {
    @Autowired
    RepositoryActores repositoryActores;

    public List<ActoresDTO> ObtenerAutores() {
       List<ActoresEntity> lista = repositoryActores.findAll();
       return lista.stream().map(this::convertirADTO)
               .collect(Collectors.toList());
    }

    private ActoresDTO convertirADTO(ActoresEntity actoresEntity) {
        ActoresDTO dto = new ActoresDTO();
        dto.setId(actoresEntity.getId());
        dto.setNombre(actoresEntity.getNombre());
        dto.setNacionalidad(actoresEntity.getNacionalidad());
        dto.setPremios_oscar(actoresEntity.getPremios_oscar());
        dto.setSitio_web(actoresEntity.getSitio_web());
        dto.setFecha_nacimiento(actoresEntity.getFecha_nacimiento());
        return dto;
    }

    public ActoresDTO InsertarActores(@Valid ActoresDTO data) {
        if (data == null || data.getNacionalidad() == null || data.getNacionalidad().isEmpty()){
            throw new IllegalArgumentException("aCTOR Y NACIONALIDAD NO PUEDEN SER NULOS");
        }
        try{
            ActoresEntity entity = ConvertirAEntity(data);
            ActoresEntity actorguardado = repositoryActores.save(entity);
            return convertirADTO(actorguardado);
        }catch (Exception e){
            log.error("Error al regiustrar actor" + e.getMessage());
            throw new ExceptionActorNotRegister( "Error al registrar ACTOR");
        }
    }

    private ActoresEntity ConvertirAEntity(@Valid ActoresDTO data) {
        ActoresEntity entity = new ActoresEntity();
        entity.setId(data.getId());
        entity.setNombre(data.getNombre());
        entity.setNacionalidad(data.getNacionalidad());
        entity.setPremios_oscar(data.getPremios_oscar());
        entity.setSitio_web(data.getSitio_web());
        entity.setFecha_nacimiento(data.getFecha_nacimiento());
        return entity;
    }

    public ActoresDTO ActualizarActor(Long id, @Valid ActoresDTO json) {
        ActoresEntity existente = repositoryActores.findById(id).orElseThrow(()-> new ExceptionActorNotFound("Actor no encontrado"));
        existente.setId(json.getId());
        existente.setNombre(json.getNombre());
        existente.setNacionalidad(json.getNacionalidad());
        existente.setPremios_oscar(json.getPremios_oscar());
        existente.setSitio_web(json.getSitio_web());
        existente.setFecha_nacimiento(json.getFecha_nacimiento());
        ActoresEntity actoresActualizado = repositoryActores.save(existente);
        return convertirADTO(actoresActualizado);
    }

    public boolean removerActor(Long id) throws EmptyResultDataAccessException {
        try{
            ActoresEntity existente = repositoryActores.findById(id).orElse(null);
            if (existente!= null){
                repositoryActores.deleteById(id);
                return true;
            } else{
                return false;
            }
        }catch (EmptyResultDataAccessException e){
            throw new EmptyResultDataAccessException("No se encontro actor con el id " + id + "para eliminar" , 1);
        }
    }
}
