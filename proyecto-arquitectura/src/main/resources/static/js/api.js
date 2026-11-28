
// AQUI VAN LAS LLAMADAS A LA API CON FETCH

API_URL = "http://localhost:8080/api/productos";

// ejemplo de función
async function cargarProductos(){
    const respuesta = await fetch(API_URL);
    const datos = await respuesta.json();

    if (!respuesta.ok) {
        throw new Error(datos.mensaje || `Error al cargar productos: ${respuesta.status}`);
    }

    return datos.productos ?? [];
}