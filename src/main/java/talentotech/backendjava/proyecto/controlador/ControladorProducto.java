package talentotech.backendjava.proyecto.controlador;
//import java.util.HashMap;
//
import java.util.List;
//
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import talentotech.backendjava.proyecto.accion.AccionProducto;
import talentotech.backendjava.proyecto.dto.PeticionProductoCrear;
import talentotech.backendjava.proyecto.dto.RespuestaProductoCrear;
//
import talentotech.backendjava.proyecto.modelo.Producto;
//
@RestController
@RequestMapping ( "/productos" )
//
public class ControladorProducto
{
  @GetMapping
  public ResponseEntity<List<Producto>> mostrarProductos ( )
  {
    return ResponseEntity.ok ( AccionProducto.getProductos ( ) ); // 200
  }
  //
  @PostMapping
  public ResponseEntity<RespuestaProductoCrear> crear ( @RequestBody PeticionProductoCrear peticionProductoCrear )
  {
    RespuestaProductoCrear respuestaProductoCrear = new RespuestaProductoCrear ( );
    //
    AccionProducto.crear ( peticionProductoCrear, respuestaProductoCrear );
    //
    //return ResponseEntity.status ( HttpStatus.CREATED ).body ( peticionProductoCrear );
    //
    return ResponseEntity.status ( HttpStatus.CREATED ).body ( respuestaProductoCrear );
  }
}