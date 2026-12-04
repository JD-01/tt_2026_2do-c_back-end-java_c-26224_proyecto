package talentotech.backendjava.proyecto;
//
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import talentotech.backendjava.proyecto.accion.AccionProducto;
//import talentotech.backendjava.proyecto.util.input.MensajeInput;
//import talentotech.backendjava.proyecto.util.input.Estados;
// -----------------
@SpringBootApplication
public class ProyectoApplication
{
	public static void main ( String[] args )
	{
		// -- Pruebas ------
		AccionProducto.cargarProductosDePrueba ( );
    // -----------------
		//
		//
		SpringApplication.run ( ProyectoApplication.class, args );
		//
		//
		// -- Pruebas ------
		//MensajeInput mensajeInput = new MensajeInput ( );
		//
		//mensajeInput
		//  .setEstadoMensaje ( Estados.IInput.EXITO, "Mensaje" )
		//	.setEstadoMensaje ( Estados.IInput.EXITO, "Mensaje de Exito" );
		//
    //System.out.println ( mensajeInput.getMensaje ( 4 ) );
    // -----------------
	}
}