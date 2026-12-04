package talentotech.backendjava.proyecto.util.input;
//
//import talentotech.backendjava.proyecto.util.input.Estados.IEstado;
//import talentotech.backendjava.proyecto.util.input.Estados.EInput;
//import talentotech.backendjava.proyecto.util.input.Estados.EInputTexto;
//import talentotech.backendjava.proyecto.util.excepcion.ExcepcionArgumentoNoValido;
//
public abstract class AnalizadorInputTexto extends AnalizadorInput implements IAnalizador
{
	protected int
    longitudMinima,
    longitudMaxima;
  //
  protected boolean
    validarSoloEspacios,
    validarLongitudExacta;
  //
  //
  protected void inicializar ( )
  {
    validarSoloEspacios   = false;
    longitudMinima        = 0;
    longitudMaxima        = 0;
    validarLongitudExacta = false;
  }
  //
  public AnalizadorInputTexto ( )
  {
    super ( );
    inicializar ( );    
  }
  //
  public AnalizadorInputTexto ( InputTexto inputTexto )
  {
    super ( inputTexto );
    inicializar ( );
  }
  //
  public AnalizadorInputTexto ( String inputTextoValor )
  {
    super ( inputTextoValor );
    inicializar ( );
  }
  //
  //
  public AnalizadorInputTexto setValidarSoloEspacios ( boolean validarSoloEspacios ) {
    this.validarSoloEspacios = validarSoloEspacios;
    return this;
  }
  //
  public AnalizadorInputTexto setLongitudMinima ( int longitudMinima ) {
    this.longitudMinima = longitudMinima;
    return this;
  }
  //
  public AnalizadorInputTexto setLongitudMaxima ( int longitudMaxima ) {
    this.longitudMaxima = longitudMaxima;
    return this;
  }
  //
  public AnalizadorInputTexto setValidarLongitudExacta ( boolean validarLongitudExacta ) {
    this.validarLongitudExacta = validarLongitudExacta;
    return this;
  }
  //
  //
  //
  public int getLongitudMinima ( ) { return longitudMinima; }
  //
  public int getLongitudMaxima ( ) { return longitudMaxima; }
  //
  public boolean getValidarSoloEspacios ( ) { return validarSoloEspacios; }
  //
  public boolean getValidarLongitudExacta ( ) { return validarLongitudExacta; }
}