package talentotech.backendjava.proyecto.modelo;
//
import java.util.HashMap;
//
import talentotech.backendjava.proyecto.util.input.Estados.IEstado;
//import talentotech.backendjava.proyecto.util.input.Estados.EInput;
import talentotech.backendjava.proyecto.util.input.Estados.EInputTexto;
import talentotech.backendjava.proyecto.i18n.EIdioma;
//
public interface IMensajes
{
  //
  public static HashMap<IEstado, String> nombre ( EIdioma idioma, int longitudMinima, int longitudMaxima )
  {
    HashMap<IEstado, String> estadosMensajes = new HashMap<> ( );
    //
    switch ( idioma )
    {
      case ES:
      case ES_AR:
        estadosMensajes.put (
          EInputTexto.NO_CONTIENE_CARACTERES,
          "El nombre no puede estar vacio. Debe contener al menos (" + longitudMinima + ") " + ( longitudMinima > 1 ? "caracteres." : "caracter." )
        );
        //
        estadosMensajes.put (
          EInputTexto.CONTIENE_SOLO_ESPACIOS,
          "El nombre no debe contener solo espacios."
        );
        //
        estadosMensajes.put (
          EInputTexto.ERROR_LONGITUD_MINIMA,
          "El nombre debe contener al menos (" + longitudMinima + ") " + ( longitudMinima > 1 ? "caracteres." : "caracter." )
        );
        //
        estadosMensajes.put (
          EInputTexto.ERROR_LONGITUD_MAXIMA,
          "El nombre debe contener un máximo de (" + longitudMaxima + ") " + ( longitudMaxima > 1 ? "caracteres." : "caracter." )
        );
        break;
      //
      case EN:
        estadosMensajes.put (
          EInputTexto.NO_CONTIENE_CARACTERES,
          "The name must contain at least (" + longitudMinima + ") " + ( longitudMinima > 1 ? "characters." : "character." )
        );
        //
        estadosMensajes.put (
          EInputTexto.CONTIENE_SOLO_ESPACIOS,
          "The name must not contain only spaces."
        );
        break;
      //
      default:
        return null;
    }
    //
    return estadosMensajes;
  }
  //
  public static HashMap<IEstado, String> categoria ( EIdioma idioma, int longitudMaxima )
  {
    HashMap<IEstado, String> estadosMensajes = new HashMap<> ( );
    //
    switch ( idioma )
    {
      case ES:
      case ES_AR:
        estadosMensajes.put (
          EInputTexto.CONTIENE_SOLO_ESPACIOS,
          "El categoría puede estar vacia pero no debe contener solo espacios."
        );
        //
        estadosMensajes.put (
          EInputTexto.ERROR_LONGITUD_MAXIMA,
          "La categoría debe contener un máximo de (" + longitudMaxima + ") " + ( longitudMaxima > 1 ? "caracteres." : "caracter." )
        );
        break;
      //
      default:
        return null;
    }
    //
    return estadosMensajes;
  }

}