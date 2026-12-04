package talentotech.backendjava.proyecto.util.input;
//
public class Estados
{
  public static interface IEstado
  { }
  //
  public static enum EInput implements IEstado
  {
    NO_ENCONTRADO,
    ENCONTRADO,
    NO_VALIDADO,
    EXITO,
    ERROR
  }
  //
  public static enum EInputTexto implements IEstado
  {
    CONTIENE_CARACTERES,
    CONTIENE_ESPACIOS,
    CONTIENE_SOLO_ESPACIOS,
    CONTIENE_DIGITOS,
    CONTIENE_SOLO_DIGITOS,
    NO_CONTIENE_CARACTERES,
    NO_CONTIENE_ESPACIOS,
    NO_CONTIENE_SOLO_ESPACIOS,
    NO_CONTIENE_DIGITOS,
    NO_CONTIENE_SOLO_DIGITOS,
    ERROR_LONGITUD_MINIMA,
    ERROR_LONGITUD_MAXIMA,
    ERROR_LONGITUD_EXACTA,
    ERROR_ESTRUCTURA_NO_VALIDA
  }
  //
  public static enum EInputNumero implements IEstado
  {
    ERROR_VALOR_MINIMO,
    ERROR_VALOR_MAXIMO,
    ERROR_NO_TIENE_COMA,
    ERROR_NO_TIENE_PUNTO,
    ERROR_NO_TIENE_COMA_O_PUNTO
  }
  //
  //
  /*
  public static interface IInput
  {
    public final int
      NO_ENCONTRADO = -3,
      ENCONTRADO    = -2,
      NO_VALIDADO   = -1,
      EXITO         = 0,
      ERROR         = 1;
  }
  //
  public static interface IInputTexto
  {
    public final int
      ERROR_NO_CONTIENE_CARACTERES = 101,
      ERROR_CONTIENE_SOLO_ESPACIOS = 102,
      ERROR_LONGITUD_MINIMA        = 103,
      ERROR_LONGITUD_MAXIMA        = 104,
      ERROR_LONGITUD_EXACTA        = 105,
      ERROR_ESTRUCTURA_NO_VALIDA   = 106,
      ERROR_CONTIENE_ESPACIOS      = 107,
      ERROR_CONTIENE_DIGITOS       = 108;
  }
  //
  public static interface IInputNumero
  {
    public final int
      ERROR_VALOR_MINIMO          = 200,
      ERROR_VALOR_MAXIMO          = 201,
      ERROR_NO_TIENE_COMA         = 202,
      ERROR_NO_TIENE_PUNTO        = 203,
      ERROR_NO_TIENE_COMA_O_PUNTO = 204;
  }
  */
}