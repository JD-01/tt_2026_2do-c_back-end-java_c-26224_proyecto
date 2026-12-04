package talentotech.backendjava.proyecto.util.input;
//
public class AnalizadorInput
{
  protected InputTexto
    inputTexto;
  //
  //
  public AnalizadorInput ( )
  {
    inputTexto = new InputTexto ( );
  }
  //
  public AnalizadorInput ( InputTexto inputTexto )
  {
    this.inputTexto = inputTexto;
  }
  //
  public AnalizadorInput ( String inputTextoValor )
  {
    inputTexto = new InputTexto ( inputTextoValor );
  }
  //
  //
  public AnalizadorInput setInputTexto ( InputTexto inputTexto ) {
    this.inputTexto = inputTexto;
    return this;
  }
  //
  //
  public InputTexto getInputTexto ( ) { return inputTexto; }
}