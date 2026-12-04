package talentotech.backendjava.proyecto.util.excepcion;
//
public class ExcepcionArgumentoNoValido extends IllegalArgumentException
{
  public ExcepcionArgumentoNoValido ( String mensaje )
  {
    super ( mensaje );
  }
}