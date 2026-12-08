( function ( ) {

  // =============================================================

// URL de la API (Back-End de Java)
const 
  URL = 'http://localhost:8080/productos';
//
// Estados de Inputs
const
  NO_ENCONTRADO = "NO_ENCONTRADO",
  ENCONTRADO    = "ENCONTRADO",
  NO_VALIDADO   = "NO_VALIDADO",
  EXITO         = "EXITO",
  ERROR         = "ERROR",
  //
  CONTIENE_CARACTERES        = "CONTIENE_CARACTERES",
  CONTIENE_ESPACIOS          = "CONTIENE_ESPACIOS",
  CONTIENE_SOLO_ESPACIOS     = "CONTIENE_SOLO_ESPACIOS",
  CONTIENE_DIGITOS           = "CONTIENE_DIGITOS",
  CONTIENE_SOLO_DIGITOS      = "CONTIENE_SOLO_DIGITOS",
  NO_CONTIENE_CARACTERES     = "NO_CONTIENE_CARACTERES",
  NO_CONTIENE_ESPACIOS       = "NO_CONTIENE_ESPACIOS",
  NO_CONTIENE_SOLO_ESPACIOS  = "NO_CONTIENE_SOLO_ESPACIOS",
  NO_CONTIENE_DIGITOS        = "NO_CONTIENE_DIGITOS",
  NO_CONTIENE_SOLO_DIGITOS   = "NO_CONTIENE_SOLO_DIGITOS",
  ERROR_LONGITUD_MINIMA      = "ERROR_LONGITUD_MINIMA",
  ERROR_LONGITUD_MAXIMA      = "ERROR_LONGITUD_MAXIMA",
  ERROR_LONGITUD_EXACTA      = "ERROR_LONGITUD_EXACTA",
  ERROR_ESTRUCTURA_NO_VALIDA = "ERROR_ESTRUCTURA_NO_VALIDA",
  //
  ERROR_VALOR_MINIMO          = "ERROR_VALOR_MINIMO",
  ERROR_VALOR_MAXIMO          = "ERROR_VALOR_MAXIMO",
  ERROR_NO_TIENE_COMA         = "ERROR_NO_TIENE_COMA",
  ERROR_NO_TIENE_PUNTO        = "ERROR_NO_TIENE_PUNTO",
  ERROR_NO_TIENE_COMA_O_PUNTO = "ERROR_NO_TIENE_COMA_O_PUNTO";

// =============================================================
// Este método se utiliza para agregar controladores de eventos 
// compatibles con la mayoría de los navegadores.
function agregarControlador ( vElemento, vTipo, vControlador )
{
  if ( vElemento.addEventListener ) {
    vElemento.addEventListener ( vTipo, vControlador, false );
  }
  else if ( vElemento.attachEvent ) {
    vElemento.attachEvent ( 'on' + vTipo, vControlador );
  }
  else {
    vElemento [ 'on' + vTipo ] = vControlador;
  }
}

// =============================================================

let evClick = function ( vEvento )
{
  //vEvento = vEvento || window.event;
  vEvento.preventDefault ( );
  //
  let vSubmit = vEvento.target || vEvento.srcElement;  
  //
  try {
    const juego = {
      "nombre"      : vSubmit.vNombre.value,
      "precio"      : vSubmit.vPrecio.value,
      "descripcion" : vSubmit.vDescripcion.value,
      "categoria"   : vSubmit.vCategoria.value,
      "disponibles" : vSubmit.vDisponibles.value
    }
    //console.log ( "Hola desde Click-Submit" );
    //
    /*
    fetch (
      URL,
      {
        method: "POST",
        headers:
        {
          "Content-Type": "application/json"
        },
        body: JSON.stringify ( juego )
    })
    .then ( datos => console.log ( datos ) );
    */
  }
  catch ( vError ) { 
    throw vError;
  }
};

// =============================================================
try {
  //
  let inputs = [
    'form-1-submit',
    'form-1-nombre',
    'form-1-precio',
    'form-1-descripcion',
    'form-1-categoria',
    'form-1-disponibles'
  ];
  //
  for ( let i = 0; i < inputs.length; i ++ ) {
    let id = inputs [ i ];
    if ( ( inputs [ i ] = document.getElementById ( id ) ) === null ) {
      throw new Error ( "No se encontró un input con el id: \"" + id + "\"." );
    }
  }
  //
  let vSubmit = inputs [ 0 ];
  vSubmit.vNombre      = inputs [ 1 ];
  vSubmit.vPrecio      = inputs [ 2 ];
  vSubmit.vDescripcion = inputs [ 3 ];
  vSubmit.vCategoria   = inputs [ 4 ];
  vSubmit.vDisponibles = inputs [ 5 ];
  //
  agregarControlador ( vSubmit, 'click', evClick );
}
catch ( vError ) {
  console.error ( "Excepción " + vError );
}
//
})();
