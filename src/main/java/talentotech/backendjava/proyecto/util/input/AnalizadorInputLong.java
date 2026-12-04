package talentotech.backendjava.proyecto.util.input;
//
public abstract class AnalizadorInputLong  extends AnalizadorInput implements IAnalizador
{
	protected long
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
  public AnalizadorInputLong ( )
  {
    super ( );
    inicializar ( );
  }
  //
  public AnalizadorInputLong ( InputTexto inputTexto )
  {
    super ( inputTexto );
    inicializar ( );
  }
  //
  public AnalizadorInputLong ( String inputTextoValor )
  {
    super ( inputTextoValor );
    inicializar ( );
  }
  //
  //
  public AnalizadorInputLong setValorMinimo ( long valorMinimo ) {
    this.valorMinimo = valorMinimo;
    return this;
  }
  //
  public AnalizadorInputLong setValorMaximo ( long valorMaximo ) {
    this.valorMaximo = valorMaximo;
    return this;
  }
  //
  public AnalizadorInputLong setPuedeSerPositivo ( boolean puedeSerPositivo ) {
    this.puedeSerPositivo = puedeSerPositivo;
    return this;
  }
  //
  public AnalizadorInputLong setPuedeSerNegativo ( boolean puedeSerNegativo ) {
    this.puedeSerNegativo = puedeSerNegativo;
    return this;
  }
}
