
// AQUI VAN LAS LLAMADAS A LA API CON FETCH

const API_URL = "http://localhost:8080/api/productos";

// ejemplo de función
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

async function consultarProducto(id){
    const respuesta = await fetch(`${API_URL}/${encodeURIComponent(id)}`);
    const datos = await respuesta.json();

    if (!respuesta.ok) {
        throw new Error(datos.mensaje || `Error al consultar producto: ${respuesta.status}`);
    }

    return datos;
}

async function registrarProducto(producto){
    return enviarProducto(API_URL, "POST", producto);
}

async function actualizarProducto(id, producto){
    const productoActualizado = { ...producto };
    delete productoActualizado.id;

    return enviarProducto(`${API_URL}/${encodeURIComponent(id)}`, "PUT", productoActualizado);
}

async function guardarProducto(producto){
    if (producto.id !== undefined && producto.id !== null && String(producto.id).trim() !== "") {
        return actualizarProducto(producto.id, producto);
    }

    return registrarProducto(producto);
}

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