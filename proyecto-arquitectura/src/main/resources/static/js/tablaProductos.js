const tablaProductos = document.getElementById("tablaProductos");
const cuerpoTabla = document.getElementById("cuerpoTablaProductos");

function obtenerElementosInventario() {
    return {
        formularioProducto: document.querySelector("#formularioProducto"),
        inputIdProducto: document.querySelector("#inputIdProducto"),
        inputNombreProducto: document.querySelector("#inputNombreProducto"),
        inputPrecioProducto: document.querySelector("#inputPrecioProducto"),
        inputStockProducto: document.querySelector("#inputStockProducto"),
        inputCategoriaProducto: document.querySelector("#inputCategoriaProducto"),
        inputImagenProducto: document.querySelector("#inputImagenProducto"),
        inputBusquedaProducto: document.querySelector("#inputBusquedaProducto"),
        cuerpoTablaProductos: document.querySelector("#cuerpoTablaProductos"),
        mensajeFormularioProducto: document.querySelector("#mensajeFormularioProducto"),
        mensajeListaProductos: document.querySelector("#mensajeListaProductos"),
        indicadorEdicion: document.querySelector("#indicadorEdicion"),
        textoIndicadorEdicion: document.querySelector("#textoIndicadorEdicion"),
        botonCancelarEdicion: document.querySelector("#botonCancelarEdicion"),
        botonGuardarProducto: document.querySelector("#botonGuardarProducto")
    };
}

const elementosInventario = obtenerElementosInventario();
let listaProductos = [];

async function iniciarTablaProductos() {
    try {
        listaProductos = await cargarProductos();
        console.log(listaProductos);
        window.interfazInventario.mostrarTablaProductos(cuerpoTabla, listaProductos);
    } catch (error) {
        console.error(error);
    }
}

cuerpoTabla.addEventListener("click", (evento) => {
    const boton = evento.target.closest("button[data-accion]");
    if (!boton) return; // El clic no fue en un botón de acción

    const { accion, idProducto } = boton.dataset;
    const fila = boton.closest("tr");
    const celda = boton.closest("td");

    const productoSeleccionado = listaProductos.find(
        (p) => String(p.id ?? p.idProducto) === String(idProducto)
    );

    console.log("idProducto del botón:", idProducto);
    console.log("producto encontrado:", productoSeleccionado);

    if (accion === "editar") {
        if (productoSeleccionado) {
            window.interfazInventario.rellenarFormularioProducto(
                elementosInventario,
                productoSeleccionado
            );
        }
    }

    if (accion === "eliminar") {
        if (!productoSeleccionado) return;
        // Llamar a tu función del backend/API pasando idProducto
        // eliminarProducto(idProducto);
    }
});

iniciarTablaProductos();