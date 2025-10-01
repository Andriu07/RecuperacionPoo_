package recuPOO_20240349_AndreaSerrano.APIRecuPOO.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import recuPOO_20240349_AndreaSerrano.APIRecuPOO.Exceptions.ExceptionActorNotFound;
import recuPOO_20240349_AndreaSerrano.APIRecuPOO.Exceptions.ExceptionDatosDuplicados;
import recuPOO_20240349_AndreaSerrano.APIRecuPOO.Models.DTO.ActoresDTO;
import recuPOO_20240349_AndreaSerrano.APIRecuPOO.Service.ActoresService;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/actores")
public class ActoresController {

    @Autowired
    ActoresService Service;

    @GetMapping("/consultarAutores")
    public List<ActoresDTO> ObtenerDatos(){
        return Service.ObtenerAutores();
    }

    @PostMapping("/registrarNuevoActor")
    public ResponseEntity<?> nuevoActor(@Valid @RequestBody ActoresDTO json, HttpServletRequest request) {
        try {
            ActoresDTO respuesta = Service.InsertarActores(json);
            if (respuesta == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "inserccion fallida",
                        "errorType", "validationError",
                        "message", "Los datos no pudieron registrarse"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "status","succes",
                    "data", respuesta
            ));
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status","error",
                    "message","Error no controlado al registrar actor",
                    "detail", e.getMessage()
            ));
        }
    }

    @PutMapping("/ActualizarActor/{id}")
    public ResponseEntity<?> modificarActor(@PathVariable Long id , @Valid @RequestBody ActoresDTO json, BindingResult bindingresult){
        if (bindingresult.hasErrors()){
            Map<String, String> errores = new HashMap<>();
            bindingresult.getFieldErrors().forEach(error ->
                    errores.put(error.getField(),error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errores);
        }
        try{
            ActoresDTO dto = Service.ActualizarActor(id ,json);
                    return ResponseEntity.ok(dto);
        }catch (ExceptionActorNotFound e){
            return ResponseEntity.notFound().build();
        }catch (ExceptionDatosDuplicados e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                    "ERROR","DuplicateData",
                    "Campo", e.getDatosDuplicados()
            ));
        }
    }

    @DeleteMapping("/EliminarActor/{id}")
    public ResponseEntity<?> eliminarActor(@PathVariable Long id){
        try{
            if (!Service.removerActor(id)){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).header("mensaje de error", "actor no encontrado").body(Map.of(
                        "Error","NOT_FOUND",
                        "message","El actor no ha sido encontrado",
                        "timeStamp", Instant.now().toString()
                ));
            }
        return ResponseEntity.ok().body(Map.of(
                "Status", "Proceso completado",
                "message", "Actor eliminado exitosamente"
        ));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status","error",
                    "message","error al eliminar actor",
                    "detail", e.getMessage()

            ));
        }
    }


}
