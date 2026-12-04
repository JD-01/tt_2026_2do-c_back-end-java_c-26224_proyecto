package talentotech.backendjava.proyecto.util.input;
//
//import talentotech.backendjava.proyecto.util.input.Estados.IEstado;
//
public abstract class AnalizadorInputInt extends AnalizadorInput implements IAnalizador
{
	protected int
    valorMinimo,
    valorMaximo;
  //
  protected boolean
    puedeSerPositivo,
    puedeSerNegativo;
  //
  protected void inicializar ( )
  {
    valorMinimo      = 0;
    valorMaximo      = 0;
    puedeSerPositivo = true;
    puedeSerNegativo = true;
  }
  //
  public AnalizadorInputInt ( )
  {
    super ( );
    inicializar ( );
  }
  //
  public AnalizadorInputInt ( InputTexto inputTexto )
  {
    super ( inputTexto );
    inicializar ( );
  }
  //
  public AnalizadorInputInt ( String inputTextoValor )
  {
    super ( inputTextoValor );
    inicializar ( );
  }
  //
  //
  public AnalizadorInputInt setValorMinimo ( int valorMinimo ) {
    this.valorMinimo = valorMinimo;
    return this;
  }
  //
  public AnalizadorInputInt setValorMaximo ( int valorMaximo ) {
    this.valorMaximo = valorMaximo;
    return this;
  }
  //
  public AnalizadorInputInt setPuedeSerPositivo ( boolean puedeSerPositivo ) {
    this.puedeSerPositivo = puedeSerPositivo;
    return this;
  }
  //
  public AnalizadorInputInt setPuedeSerNegativo ( boolean puedeSerNegativo ) {
    this.puedeSerNegativo = puedeSerNegativo;
    return this;
  }
}