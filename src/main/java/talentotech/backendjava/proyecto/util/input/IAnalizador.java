package talentotech.backendjava.proyecto.util.input;
//
import talentotech.backendjava.proyecto.util.input.Estados.IEstado;
//
public interface IAnalizador
{
  public abstract IEstado validar ( );
  //
  public abstract String sanear ( );
}