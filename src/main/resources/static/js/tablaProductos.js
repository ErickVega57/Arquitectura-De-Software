const tablaProductos = document.getElementById("tablaProductos");
const cuerpoTabla = document.getElementById("cuerpoTablaProductos");

function obtenerElementosInventario() {
    return {
        formularioProducto: document.querySelector("#formularioProducto"),
        formularioBusquedaProducto: document.querySelector("#formularioBusquedaProducto"),
        inputIdProducto: document.querySelector("#inputIdProducto"),
        inputNombreProducto: document.querySelector("#inputNombreProducto"),
        inputPrecioProducto: document.querySelector("#inputPrecioProducto"),
        inputStockProducto: document.querySelector("#inputStockProducto"),
        inputCategoriaProducto: document.querySelector("#inputCategoriaProducto"),
        inputImagenProducto: document.querySelector("#inputImagenProducto"),
        inputBusquedaProducto: document.querySelector("#inputBusquedaProducto"),
        botonBuscarProducto: document.querySelector("#botonBuscarProducto"),
        cuerpoTablaProductos: document.querySelector("#cuerpoTablaProductos"),
        mensajeFormularioProducto: document.querySelector("#mensajeFormularioProducto"),
        mensajeListaProductos: document.querySelector("#mensajeListaProductos"),
        indicadorEdicion: document.querySelector("#indicadorEdicion"),
        textoIndicadorEdicion: document.querySelector("#textoIndicadorEdicion"),
        botonCancelarEdicion: document.querySelector("#botonCancelarEdicion"),
        botonGuardarProducto: document.querySelector("#botonGuardarProducto"),
        dialogoConfirmarEliminacion: document.querySelector("#dialogoConfirmarEliminacion"),
        nombreProductoEliminar: document.querySelector("#nombreProductoEliminar"),
        mensajeConfirmacionEliminacion: document.querySelector("#mensajeConfirmacionEliminacion"),
        botonCancelarEliminar: document.querySelector("#botonCancelarEliminar"),
        botonConfirmarEliminar: document.querySelector("#botonConfirmarEliminar")
    };
}

const elementosInventario = obtenerElementosInventario();
let listaProductos = [];
let idProductoPendiente = null;

elementosInventario.formularioBusquedaProducto.addEventListener("submit", async (evento) => {
    evento.preventDefault();
    window.interfazInventario.limpiarMensaje(elementosInventario.mensajeListaProductos);

    const id = Number(elementosInventario.inputBusquedaProducto.value);
    if (!Number.isSafeInteger(id) || id < 1 || id > 2147483647) {
        window.interfazInventario.mostrarMensaje(
            elementosInventario.mensajeListaProductos,
            "Ingresa un ID entero positivo válido."
        );
        return;
    }

    const textoBotonOriginal = elementosInventario.botonBuscarProducto.textContent;
    elementosInventario.botonBuscarProducto.disabled = true;
    elementosInventario.botonBuscarProducto.textContent = "Buscando...";
    listaProductos = [];
    cuerpoTabla.replaceChildren();
    window.interfazInventario.mostrarMensaje(
        elementosInventario.mensajeListaProductos,
        "Buscando producto..."
    );

    try {
        const resultado = await consultarProducto(id);
        if (!resultado.producto) {
            throw new Error("La API no devolvió el producto solicitado.");
        }

        listaProductos = [resultado.producto];
        window.interfazInventario.mostrarTablaProductos(cuerpoTabla, listaProductos);
        window.interfazInventario.mostrarMensaje(
            elementosInventario.mensajeListaProductos,
            resultado.mensaje || `Producto con ID ${id} encontrado.`
        );
    } catch (error) {
        console.error(error);
        listaProductos = [];
        cuerpoTabla.replaceChildren();
        window.interfazInventario.mostrarMensaje(
            elementosInventario.mensajeListaProductos,
            error.message
        );
    } finally {
        elementosInventario.botonBuscarProducto.disabled = false;
        elementosInventario.botonBuscarProducto.textContent = textoBotonOriginal;
    }
});

elementosInventario.botonCancelarEdicion.addEventListener("click", () => {
    window.interfazInventario.limpiarFormularioProducto(elementosInventario);
});

elementosInventario.formularioProducto.addEventListener("reset", () => {
    elementosInventario.indicadorEdicion.hidden = true;
    elementosInventario.textoIndicadorEdicion.textContent = "";
    elementosInventario.botonGuardarProducto.textContent = "Guardar producto";
});

elementosInventario.formularioProducto.addEventListener("submit", async (evento) => {
    evento.preventDefault();
    window.interfazInventario.limpiarMensaje(elementosInventario.mensajeFormularioProducto);

    const id = elementosInventario.inputIdProducto.value.trim();
    const producto = {
        nombre: elementosInventario.inputNombreProducto.value.trim(),
        precio: Number(elementosInventario.inputPrecioProducto.value),
        stock: Number(elementosInventario.inputStockProducto.value),
        categoria: elementosInventario.inputCategoriaProducto.value,
        nombreImagen: "SinNombre.png"
    };

    if (id !== "") {
        producto.id = Number(id);
    }

    const textoBotonOriginal = elementosInventario.botonGuardarProducto.textContent;
    elementosInventario.botonGuardarProducto.disabled = true;
    elementosInventario.botonGuardarProducto.textContent = "Guardando...";

    try {
        const resultado = await guardarProducto(producto);
        window.interfazInventario.limpiarFormularioProducto(elementosInventario);
        window.interfazInventario.mostrarMensaje(
            elementosInventario.mensajeFormularioProducto,
            resultado.mensaje || (id ? "Producto actualizado correctamente." : "Producto registrado correctamente.")
        );

        try {
            listaProductos = await cargarProductos();
            window.interfazInventario.mostrarTablaProductos(cuerpoTabla, listaProductos);
        } catch (error) {
            console.error(error);
            window.interfazInventario.mostrarMensaje(
                elementosInventario.mensajeListaProductos,
                `El producto se guardó, pero no se pudo recargar la lista: ${error.message}`
            );
        }
    } catch (error) {
        console.error(error);
        elementosInventario.botonGuardarProducto.textContent = textoBotonOriginal;
        window.interfazInventario.mostrarMensaje(
            elementosInventario.mensajeFormularioProducto,
            `No se pudo guardar el producto: ${error.message}`
        );
    } finally {
        elementosInventario.botonGuardarProducto.disabled = false;
    }
});

elementosInventario.botonCancelarEliminar.addEventListener("click", () => {
    elementosInventario.dialogoConfirmarEliminacion.close();
});

elementosInventario.dialogoConfirmarEliminacion.addEventListener("click", (evento) => {
    if (evento.target === elementosInventario.dialogoConfirmarEliminacion) {
        elementosInventario.dialogoConfirmarEliminacion.close();
    }
});

elementosInventario.dialogoConfirmarEliminacion.addEventListener("close", () => {
    idProductoPendiente = null;
    elementosInventario.botonConfirmarEliminar.disabled = false;
    elementosInventario.mensajeConfirmacionEliminacion.textContent = "";
});

elementosInventario.botonConfirmarEliminar.addEventListener("click", async () => {
    if (idProductoPendiente === null) return;

    const id = idProductoPendiente;
    elementosInventario.botonConfirmarEliminar.disabled = true;
    elementosInventario.mensajeConfirmacionEliminacion.textContent = "Eliminando producto...";
    try {
        await eliminarProducto(id);
        listaProductos = listaProductos.filter(
            (producto) => String(producto.id ?? producto.idProducto) !== id
        );

        window.interfazInventario.mostrarTablaProductos(cuerpoTabla, listaProductos);
        window.interfazInventario.mostrarMensaje(
            elementosInventario.mensajeListaProductos,
            "Producto eliminado correctamente."
        );

        elementosInventario.dialogoConfirmarEliminacion.close();
    } catch (error) {
        console.error(error);
        elementosInventario.mensajeConfirmacionEliminacion.textContent =
            `No se pudo eliminar el producto: ${error.message}`;
        elementosInventario.botonConfirmarEliminar.disabled = false;
    }
});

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

    const productoSeleccionado = listaProductos.find(
        (p) => String(p.id ?? p.idProducto) === String(idProducto)
    );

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

        const nombreProducto = productoSeleccionado.nombre ??
            productoSeleccionado.nombreProducto ??
            `ID ${idProducto}`;
        elementosInventario.nombreProductoEliminar.textContent = nombreProducto;
        elementosInventario.mensajeConfirmacionEliminacion.textContent = "";
        elementosInventario.botonConfirmarEliminar.disabled = false;
        idProductoPendiente = String(idProducto);
        elementosInventario.dialogoConfirmarEliminacion.showModal();
    }
});

iniciarTablaProductos();

// --- LÓGICA FALTANTE PARA CHECKBOXES Y BORRADO MÚLTIPLE ---

// 1. Seleccionar/Deseleccionar todos los checkboxes
const checkboxTodos = document.getElementById("checkboxSeleccionarTodos");
if (checkboxTodos) {
    checkboxTodos.addEventListener("change", (evento) => {
        const checkboxes = document.querySelectorAll(".checkboxProducto");
        checkboxes.forEach((cb) => cb.checked = evento.target.checked);
    });
}

// 2. Botón superior para eliminar registros seleccionados en bloque
const botonEliminarVarios = document.getElementById("botonEliminarSeleccionados");
if (botonEliminarVarios) {
    botonEliminarVarios.addEventListener("click", async () => {
        const seleccionados = Array.from(document.querySelectorAll(".checkboxProducto:checked"));
        
        if (seleccionados.length === 0) {
            window.interfazInventario.mostrarMensaje(
                elementosInventario.mensajeListaProductos,
                "Selecciona al menos un producto para eliminar."
            );
            return;
        }

        if (!confirm(`¿Seguro que deseas eliminar ${seleccionados.length} producto(s)?`)) return;

        botonEliminarVarios.disabled = true;
        window.interfazInventario.mostrarMensaje(
            elementosInventario.mensajeListaProductos,
            "Eliminando productos seleccionados..."
        );
        
        try {
            for (const cb of seleccionados) {
                await eliminarProducto(cb.value);
            }
            if (checkboxTodos) checkboxTodos.checked = false;
            await iniciarTablaProductos();
            window.interfazInventario.mostrarMensaje(
                elementosInventario.mensajeListaProductos,
                "Productos seleccionados eliminados correctamente."
            );
        } catch (error) {
            console.error(error);
            window.interfazInventario.mostrarMensaje(
                elementosInventario.mensajeListaProductos,
                `Ocurrió un error al eliminar algunos productos: ${error.message}`
            );
        } finally {
            botonEliminarVarios.disabled = false;
        }
    });
}