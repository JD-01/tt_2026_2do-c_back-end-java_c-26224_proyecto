package talentotech.backendjava.proyecto.util.input;
//
import talentotech.backendjava.proyecto.util.input.Estados.IEstado;
import talentotech.backendjava.proyecto.util.input.Estados.EInput;
//
public class Input
{
  protected IEstado estado;
  //
  public Input ( )
  {
    estado = EInput.NO_VALIDADO;
  }
  //
  public Input setEstado ( IEstado estado ) {
    this.estado = estado;
    return this;
  }
  //
  public IEstado getEstado ( ) { return estado; }
}