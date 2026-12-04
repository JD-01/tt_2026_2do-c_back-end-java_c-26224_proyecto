package talentotech.backendjava.proyecto.util.input;
//
import java.util.HashMap;
//
import talentotech.backendjava.proyecto.util.input.Estados.IEstado;
//
public class MensajeInput
{
  protected HashMap<IEstado, String> estadosMensajes;
  //
  public MensajeInput ( )
  {
    this.estadosMensajes = new HashMap<> ( );
  }
  //
  public MensajeInput ( HashMap<IEstado, String> estadosMensajes )
  {
    this.estadosMensajes = estadosMensajes;
  }
  //
  public MensajeInput setEstadoMensaje ( IEstado estado, String mensaje )
  {
    estadosMensajes.put ( estado, mensaje );
    return this;
  }
  //
  public String getMensaje ( IEstado estado )
  {
    return estadosMensajes.get ( estado );
  }
}