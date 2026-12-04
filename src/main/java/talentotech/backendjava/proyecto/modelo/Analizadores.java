package talentotech.backendjava.proyecto.modelo;
//
import talentotech.backendjava.proyecto.util.input.Estados.IEstado;
//import talentotech.backendjava.proyecto.util.input.Estados.EInput;
import talentotech.backendjava.proyecto.util.input.Estados.EInputTexto;
import talentotech.backendjava.proyecto.util.input.InputTexto;
import talentotech.backendjava.proyecto.util.input.AnalizadorInputTexto;
import talentotech.backendjava.proyecto.util.input.IValidador;
//import talentotech.backendjava.proyecto.util.input.MensajeInput;
//
public class Analizadores
{
  //
  public static IEstado validacionTipo1 ( AnalizadorInputTexto analizadorInputTexto )
  {
    String  valor  = analizadorInputTexto.getInputTexto ( ).getValor ( );
    IEstado estado; //= EInput.EXITO;
    //
    if ( analizadorInputTexto.getLongitudMinima ( ) > 0 
         && ( estado = IValidador.esVacio ( valor ) ) == EInputTexto.NO_CONTIENE_CARACTERES) {
        analizadorInputTexto.getInputTexto ( ).setEstado ( estado );
        return estado;
    }
    //
    if ( analizadorInputTexto.getValidarSoloEspacios ( )
          && ( estado = IValidador.tieneSoloEspacios ( valor ) ) == EInputTexto.CONTIENE_SOLO_ESPACIOS ) {
      analizadorInputTexto.getInputTexto ( ).setEstado ( estado );
      return estado;
    }
    //
    estado = IValidador.validarLongitud (
      valor, analizadorInputTexto.getLongitudMinima ( ), analizadorInputTexto.getLongitudMaxima ( ), analizadorInputTexto.getValidarLongitudExacta ( )
    );
    //
    analizadorInputTexto.getInputTexto ( ).setEstado ( estado );
    return estado;
  }
  //
  // Analizador de Nombre y Categoria
  public static class AnalizadorNombre extends AnalizadorInputTexto
  {
    public AnalizadorNombre ( ) { super ( ); }
    //
    public AnalizadorNombre ( InputTexto inputTexto ) { super ( inputTexto ); }
    //
    public AnalizadorNombre ( String inputTextoValor ) { super ( inputTextoValor ); }
    //
    //
    public IEstado validar ( )
    {
      return Analizadores.validacionTipo1 ( this );
    }
    //
    public String sanear ( )
    {
      return inputTexto.getValor ( ).trim ( ).toLowerCase ( );
    }
  }
  //
  //
  public static class AnalizadorPrecio
  {

  }
  //
  public static class AnalizadorDescripcion extends AnalizadorInputTexto
  {
    public AnalizadorDescripcion ( ) { super ( ); }
    //
    public AnalizadorDescripcion ( InputTexto inputTexto ) { super ( inputTexto ); }
    //
    public AnalizadorDescripcion ( String inputTextoValor ) { super ( inputTextoValor ); }
    //
    //
    public IEstado validar ( )
    {
      return Analizadores.validacionTipo1 ( this );
    }
    //
    public String sanear ( )
    {
      return inputTexto.getValor ( ).trim ( ).toLowerCase ( );
    }
  }  
  //
  //
  public static class AnalizadorCategoria extends AnalizadorInputTexto
  {
    public AnalizadorCategoria ( ) { super ( ); }
    //
    public AnalizadorCategoria ( InputTexto inputTexto ) { super ( inputTexto ); }
    //
    public AnalizadorCategoria ( String inputTextoValor ) { super ( inputTextoValor ); }
    //
    //
    public IEstado validar ( )
    {
      return Analizadores.validacionTipo1 ( this );
    }
    //
    public String sanear ( )
    {
      return inputTexto.getValor ( ).trim ( ).toLowerCase ( );
    }
  }
  //
  //
  public static class AnalizadorDisponibles
  {

  }  
}