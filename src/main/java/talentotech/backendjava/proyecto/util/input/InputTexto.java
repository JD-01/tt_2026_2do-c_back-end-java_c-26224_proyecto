package talentotech.backendjava.proyecto.util.input;
//
public class InputTexto extends Input
{
  protected String valor;
  //
  public InputTexto ( )
  {
    super ( );
    valor = "";
  }
  //
  public InputTexto ( String valor )
  {
    super ( );
    this.valor = valor;
  }
  //
  public InputTexto setValor ( String valor ) {
    this.valor = valor;
    return this;
  }
  //
  public String getValor ( ) { return valor; }
}