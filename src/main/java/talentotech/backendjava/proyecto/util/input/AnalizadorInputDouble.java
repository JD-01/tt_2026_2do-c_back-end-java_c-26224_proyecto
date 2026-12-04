package talentotech.backendjava.proyecto.util.input;
//
public abstract class AnalizadorInputDouble extends AnalizadorInput implements IAnalizador
{
	protected double
    valorMinimo,
    valorMaximo;
  //
  protected boolean
    puedeSerPositivo,
    puedeSerNegativo;
  //
  protected void inicializar ( )
  {
    valorMinimo      = 0.0;
    valorMaximo      = 0.0;
    puedeSerPositivo = true;
    puedeSerNegativo = true;
  }
  //
  public AnalizadorInputDouble ( )
  {
    super ( );
    inicializar ( );
  }
  //
  public AnalizadorInputDouble ( InputTexto inputTexto )
  {
    super ( inputTexto );
    inicializar ( );
  }
  //
  public AnalizadorInputDouble ( String inputTextoValor )
  {
    super ( inputTextoValor );
    inicializar ( );
  }
  //
  //
  public AnalizadorInputDouble setValorMinimo ( double valorMinimo ) {
    this.valorMinimo = valorMinimo;
    return this;
  }
  //
  public AnalizadorInputDouble setValorMaximo ( int valorMaximo ) {
    this.valorMaximo = valorMaximo;
    return this;
  }
  //
  public AnalizadorInputDouble setPuedeSerPositivo ( boolean puedeSerPositivo ) {
    this.puedeSerPositivo = puedeSerPositivo;
    return this;
  }
  //
  public AnalizadorInputDouble setPuedeSerNegativo ( boolean puedeSerNegativo ) {
    this.puedeSerNegativo = puedeSerNegativo;
    return this;
  }
}
