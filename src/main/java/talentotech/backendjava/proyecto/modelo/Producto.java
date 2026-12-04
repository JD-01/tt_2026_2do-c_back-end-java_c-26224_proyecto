package talentotech.backendjava.proyecto.modelo;
//
public class Producto
{
  //
  private int    id;
  private String nombre;
  private double precio;
  private int    disponibles;
  private String categoria;

  //
  public Producto ( )
  {
    inicializar ( 0, null, 0.0, null, 0 );
  }
  //
  public Producto ( String nombre )
  {
    inicializar ( 0, nombre, 0.0, null, 0 );
  }
  //
  public Producto ( String nombre, double precio )
  {
    inicializar ( 0, nombre, precio, null, 0 );
  }
  //
  public Producto ( String nombre, double precio, String categoria )
  {
    inicializar ( 0, nombre, precio, categoria, 0 );
  }
  //
  public Producto ( String nombre, double precio, String categoria, int disponibles )
  {
    inicializar ( 0, nombre, precio, categoria, disponibles );
  }
  //
  protected void inicializar ( int id, String nombre, double precio, String categoria, int disponibles )
  {
    this.id          = id;
    this.nombre      = nombre;
    this.precio      = precio;
    this.categoria   = categoria;
    this.disponibles = disponibles;
  }
  //
  //
  public Producto setId ( int id ) {
    this.id = id;
    return this;
  }
  //
  public Producto setNombre ( String nombre ) {
    this.nombre = nombre;
    return this;
  }
  public Producto setPrecio ( double precio ) {
    this.precio = precio;
    return this;
  }
  public Producto setCategoria ( String categoria ) {
    this.categoria = categoria;
    return this;
  }
  public Producto setDisponibles ( int disponibles ) {
    this.disponibles = disponibles;
    return this;
  }
  //
  public int    getId ( ) { return id; }
  public String getNombre ( ) { return nombre; }
  public double getPrecio ( ) { return precio; }
  public String getCategoria ( ) { return categoria; }
  public int    getDisponibles ( ) { return disponibles; }
}
