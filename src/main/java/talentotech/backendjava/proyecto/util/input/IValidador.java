package talentotech.backendjava.proyecto.util.input;
//
import talentotech.backendjava.proyecto.util.input.Estados.IEstado;
import talentotech.backendjava.proyecto.util.input.Estados.EInput;
import talentotech.backendjava.proyecto.util.input.Estados.EInputTexto;
//
import talentotech.backendjava.proyecto.util.excepcion.ExcepcionArgumentoNoValido;
//
public interface IValidador
{
  //
  public static IEstado esVacio ( String s )
  {
    if ( s == null
         || s.length ( ) == 0 ) {
      return EInputTexto.NO_CONTIENE_CARACTERES;
    }
    //
    return EInputTexto.CONTIENE_CARACTERES;
  }
  //
  public static IEstado tieneSoloEspacios ( String s )
  {
    if ( s.length ( ) > 0 
         && s.trim ( ).length ( ) == 0 ) {
      return EInputTexto.CONTIENE_SOLO_ESPACIOS;
    }
    //
    return EInputTexto.NO_CONTIENE_SOLO_ESPACIOS;
  }
  //
  //
  public static IEstado validarLongitud ( String s, int longitudMinima, int longitudMaxima, boolean validarLongitudExacta )
  {
    if ( longitudMaxima < 0 ) {
      throw new ExcepcionArgumentoNoValido (
        "ExcepcionArgumentoNoValido.\nAnalizadorInputTexto.validarLongitud:\n" +
        "El valor pasado al parámetro \"longitudMaxima\" no puede ser negativo: " + longitudMaxima
      );
    }
    //
    int longitud  = s.length ( );
    int lonMinAbs = Math.abs ( longitudMinima );
    //
    if ( ( longitudMinima > 0
           && longitud < longitudMinima )
         || ( longitudMinima < 0
              && longitud > 0
              && longitud < lonMinAbs ) ) {
      //
      return ( validarLongitudExacta && lonMinAbs == longitudMaxima )
             ? EInputTexto.ERROR_LONGITUD_EXACTA
             : EInputTexto.ERROR_LONGITUD_MINIMA;
    }
    //
	  if ( longitudMaxima > 0
         && longitud > longitudMaxima ) {
      //
      return ( validarLongitudExacta && longitudMaxima == lonMinAbs )
             ? EInputTexto.ERROR_LONGITUD_EXACTA
             : EInputTexto.ERROR_LONGITUD_MAXIMA;
	  }
	  //
	  return EInput.EXITO;
  }
  //
  public static IEstado validarNumeroEntero ( String s, int valorMinimo, int valorMaximo, boolean validarLongitudExacta )
  {

	  return EInput.EXITO;
  }
  //
  public static IEstado validarNumeroDecimal ( String s, int longitudMinima, int longitudMaxima, boolean validarLongitudExacta )
  {

	  return EInput.EXITO;
  }
}
