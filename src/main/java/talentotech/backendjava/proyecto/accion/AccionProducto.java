package talentotech.backendjava.proyecto.accion;
//
import talentotech.backendjava.proyecto.dto.PeticionProductoCrear;
import talentotech.backendjava.proyecto.dto.RespuestaProductoCrear;
import talentotech.backendjava.proyecto.modelo.Producto;
import talentotech.backendjava.proyecto.modelo.Analizadores.AnalizadorNombre;
import talentotech.backendjava.proyecto.modelo.Analizadores.AnalizadorCategoria;
import talentotech.backendjava.proyecto.modelo.IMensajes;
import talentotech.backendjava.proyecto.util.input.Estados.IEstado;
import talentotech.backendjava.proyecto.util.input.Estados.EInput;
//import talentotech.backendjava.proyecto.util.input.InputTexto;
//import talentotech.backendjava.proyecto.util.input.Estados.EInputTexto;
import talentotech.backendjava.proyecto.util.input.MensajeInput;
import talentotech.backendjava.proyecto.i18n.EIdioma;
//
import java.util.ArrayList;
//
public class AccionProducto
{
  private static
    ArrayList<Producto> productos = new ArrayList<Producto> ( );
  //
  private static
    int contadorId = 0;
  //
  public static void crear ( PeticionProductoCrear peticionProductoCrear, RespuestaProductoCrear respuestaProductoCrear )
  {
    // ----------------------------------------------------------------
    // Analizar nombre del producto
    //
    AnalizadorNombre analizadorNombre = new AnalizadorNombre ( peticionProductoCrear.nombre );
    //
    analizadorNombre
      .setLongitudMinima ( 1 )
      .setLongitudMaxima ( 10 )
      .setValidarSoloEspacios ( true );
    //
    IEstado estado = analizadorNombre.validar ( );
    //
    respuestaProductoCrear.nombre[0] = estado.toString ( );
    if ( estado != EInput.EXITO )
    {
      respuestaProductoCrear.productoCreado = false;
      respuestaProductoCrear.nombre[1] = new MensajeInput (
        IMensajes.nombre ( EIdioma.ES, analizadorNombre.getLongitudMinima ( ), analizadorNombre.getLongitudMaxima ( ) )
      ).getMensaje ( estado );
    }
    //
    // ----------------------------------------------------------------
    // Analizar precio del producto
    //
    
    // 
    // ----------------------------------------------------------------
    // Analizar categoria del producto
    AnalizadorCategoria analizadorCategoria = new AnalizadorCategoria ( peticionProductoCrear.categoria );
    //
    analizadorCategoria
      .setLongitudMinima ( 0 )
      .setLongitudMaxima ( 255 )
      .setValidarSoloEspacios ( true );
    //
    estado = analizadorCategoria.validar ( );
    //
    respuestaProductoCrear.categoria[0] = estado.toString ( );
    if ( estado != EInput.EXITO ) {
      respuestaProductoCrear.productoCreado = false;
      respuestaProductoCrear.categoria[1] = new MensajeInput (
        IMensajes.categoria ( EIdioma.ES, analizadorCategoria.getLongitudMaxima ( ) )
      ).getMensaje ( estado );
    }
    //
    // ----------------------------------------------------------------
    // Analizar descripcion del producto


  }
  //
  public static ArrayList<Producto> getProductos ( )
  {
    return productos;
  }
  //
  //
  public static void cargarProductosDePrueba ( )
  {
    productos.add ( new Producto ( "Producto-1", 5.50, "Categoría A", 10 ).setId ( ++contadorId ) );
    productos.add ( new Producto ( "Producto-2", 5.50, "Categoría B", 20 ).setId ( ++contadorId ) );
    productos.add ( new Producto ( "Producto-3", 5.50, "Categoría A", 10 ).setId ( ++contadorId ) );
    productos.add ( new Producto ( "Producto-4", 5.50, "Categoría B", 5 ).setId ( ++contadorId ) );
    productos.add ( new Producto ( "Producto-5", 5.50, "Categoría A", 12 ).setId ( ++contadorId ) );
    productos.add ( new Producto ( "Producto-6", 5.50, "Categoría B", 16 ).setId ( ++contadorId ) );
    productos.add ( new Producto ( "Producto-7", 5.50, "Categoría A", 40 ).setId ( ++contadorId ) );
    productos.add ( new Producto ( "Producto-8", 5.50, "Categoría B", 31 ).setId ( ++contadorId ) ); 
    productos.add ( new Producto ( "Producto-9", 5.50, "Categoría A", 23 ).setId ( ++contadorId ) );
    productos.add ( new Producto ( "Producto-10", 5.50, "Categoría B", 9 ).setId ( ++contadorId ) );        
  }
}
