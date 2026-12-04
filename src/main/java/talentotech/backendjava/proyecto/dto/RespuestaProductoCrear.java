package talentotech.backendjava.proyecto.dto;
//
import com.fasterxml.jackson.annotation.JsonProperty;
//
public class RespuestaProductoCrear
{
  @JsonProperty ( "producto-creado" )
  public boolean productoCreado = true;
  //
  public String [ ] nombre      = new String [2];
  public String [ ] precio      = new String [2];
  public String [ ] categoria   = new String [2];
  public String [ ] disponibles = new String [2];
}