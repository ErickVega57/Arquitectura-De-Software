// AQUI VAN LAS LLAMADAS A LA API CON FETCH

const API_URL = "http://localhost:8080/api/productos";

/**
 * Realiza una petición GET para cargar todo el catálogo del inventario.
 * @returns {Array} Lista de productos devuelta por el servidor.
 */
async function cargarProductos(){
    const respuesta = await fetch(API_URL);
    const datos = await respuesta.json();

    if (!respuesta.ok) {
        throw new Error(datos.mensaje || `Error al cargar productos: ${respuesta.status}`);
    }

    if (!Array.isArray(datos.productos)) {
        throw new Error("Respuesta de la API inválida: se esperaba una lista en 'productos'.");
    }

    return datos.productos;
}

/**
 * Consulta un producto específico utilizando su ID mediante una petición GET.
 * @param {Number} id Identificador del producto a buscar.
 */
async function consultarProducto(id){
    const respuesta = await fetch(`${API_URL}/${encodeURIComponent(id)}`);
    const datos = await respuesta.json();

    if (!respuesta.ok) {
        throw new Error(datos.mensaje || `Error al consultar producto: ${respuesta.status}`);
    }

    return datos;
}

/**
 * Registra un producto completamente nuevo en base de datos.
 * @param {Object} producto Datos obtenidos del formulario de UI.
 */
async function registrarProducto(producto){
    return enviarProducto(API_URL, "POST", producto);
}

/**
 * Sobrescribe un producto existente. Evita enviar el ID en el cuerpo JSON 
 * ya que la API lo recibe desde la URL.
 * @param {Number} id ID extraído de la UI al presionar 'Editar'.
 * @param {Object} producto Nuevos datos del producto.
 */
async function actualizarProducto(id, producto){
    const productoActualizado = { ...producto };
    delete productoActualizado.id;

    return enviarProducto(`${API_URL}/${encodeURIComponent(id)}`, "PUT", productoActualizado);
}

/**
 * Función enrutadora: decide si el formulario debe crear o actualizar 
 * un producto basándose en si existe un ID válido.
 * @param {Object} producto Objeto construido desde el DOM.
 */
async function guardarProducto(producto){
    if (producto.id !== undefined && producto.id !== null && String(producto.id).trim() !== "") {
        return actualizarProducto(producto.id, producto);
    }
    return registrarProducto(producto);
}

/**
 * Utilidad genérica para realizar las peticiones asíncronas de guardado.
 * @param {String} url Ruta de la API.
 * @param {String} metodo POST o PUT.
 * @param {Object} producto Cuerpo a serializar en JSON.
 */
async function enviarProducto(url, metodo, producto){
    const respuesta = await fetch(url, {
        method: metodo,
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(producto)
    });
    const datos = await respuesta.json();

    if (!respuesta.ok) {
        throw new Error(datos.mensaje || `Error al guardar producto: ${respuesta.status}`);
    }

    return datos;
}

/**
 * Emite una petición DELETE a la API para borrar un registro.
 * @param {Number} id El identificador a borrar.
 */
async function eliminarProducto(id){
    const respuesta = await fetch(`${API_URL}/${encodeURIComponent(id)}`, {
        method: "DELETE"
    });
    const datos = await respuesta.json();

    if (!respuesta.ok) {
        throw new Error(datos.mensaje || `Error al eliminar producto: ${respuesta.status}`);
    }

    return datos;
}