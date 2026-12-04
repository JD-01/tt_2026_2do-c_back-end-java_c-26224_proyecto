package talentotech.backendjava.proyecto.controlador;
//
import java.util.List;
//
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import talentotech.backendjava.proyecto.accion.AccionProducto;
//
import talentotech.backendjava.proyecto.modelo.Producto;
//
@RestController
@RequestMapping ( "/" )
//
public class ControladorMain
{
  @GetMapping
  public ResponseEntity<List<Producto>> devolverProductos ( )
  {
    //return ResponseEntity.ok ( ).build ( ); // 200
    return ResponseEntity.ok ( AccionProducto.getProductos ( ) ); // 200
  }
}