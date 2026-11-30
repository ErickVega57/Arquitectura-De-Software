const FORMATO_MONEDA = "MXN";
const LOCALE_MONEDA = "es-MX";

function mostrarMensaje(elemento, mensaje) {
    elemento.textContent = mensaje;
}

function limpiarMensaje(elemento) {
    mostrarMensaje(elemento, "");
}

function mostrarErroresFormulario(elemento, errores) {
    mostrarMensaje(elemento, errores.join(" "));
}

function crearCelda(texto) {
    const celda = document.createElement("td");
    celda.textContent = texto;
    return celda;
}

function crearCeldaAcciones(idProducto) {
    const celda = document.createElement("td");
    const botonEditar = document.createElement("button");
    const botonEliminar = document.createElement("button");

    botonEditar.type = "button";
    botonEditar.className = "botonEditarProducto";
   
    botonEditar.dataset.accion = "editar";
    botonEditar.dataset.idProducto = String(idProducto);

    agregarImagenElemento(botonEditar, "../img/icono-editar.png", "iconoAccion","iconoEditarProducto");

    botonEliminar.type = "button";
    botonEliminar.className = "botonEliminarProducto";

    botonEliminar.dataset.accion = "eliminar";
    botonEliminar.dataset.idProducto = String(idProducto);

    agregarImagenElemento(botonEliminar, "../img/icono-eliminar.png", "iconoAccion","iconoEliminarProducto");

    celda.append(botonEditar, botonEliminar);
    return celda;
}

function agregarImagenElemento(elemento, rutaImg, claseImg, idImg, alt=""){
    const imagen = document.createElement("img");
    imagen.src = rutaImg;
    imagen.className = claseImg;
    imagen.id = idImg;
    imagen.alt = alt;
    elemento.appendChild(imagen);
}

function crearFilaProducto(producto) {
    const fila = document.createElement("tr");

    const id = producto.id ?? producto.idProducto;
    const nombre = producto.nombre ?? producto.nombreProducto ?? "";
    const precio = Number(producto.precio ?? producto.precioProducto ?? 0);
    const stock = producto.stock ?? producto.stockProducto ?? 0;
    const categoria = producto.categoria ?? producto.categoriaProducto ?? "";

    // Nueva celda para el checkbox de selección múltiple
    const celdaCheckbox = document.createElement("td");
    const checkbox = document.createElement("input");
    checkbox.type = "checkbox";
    checkbox.className = "checkboxProducto";
    checkbox.value = String(id);
    celdaCheckbox.appendChild(checkbox);

    fila.append(
        celdaCheckbox,
        crearCelda(String(id)),
        crearCelda(nombre),
        crearCelda(
            precio.toLocaleString(LOCALE_MONEDA, {
                style: "currency",
                currency: FORMATO_MONEDA
            })
        ),
        crearCelda(String(stock)),
        crearCelda(categoria),
        crearCeldaAcciones(id)
    );

    return fila;
}

function mostrarTablaProductos(elemento, productos) {
    elemento.replaceChildren();

    if (productos.length === 0) {
        const filaVacia = document.createElement("tr");
        const celdaVacia = document.createElement("td");

        celdaVacia.colSpan = 7;
        celdaVacia.textContent = "No hay productos registrados.";
        filaVacia.appendChild(celdaVacia);
        elemento.appendChild(filaVacia);
        return;
    }

    productos.forEach((producto) => {
        elemento.appendChild(crearFilaProducto(producto));
    });
}

function rellenarFormularioProducto(elementos, producto) {
    const id = producto.id ?? producto.idProducto ?? "";
    const nombre = producto.nombre ?? producto.nombreProducto ?? "";
    const precio = producto.precio ?? producto.precioProducto ?? "";
    const stock = producto.stock ?? producto.stockProducto ?? "";
    const categoria = producto.categoria ?? producto.categoriaProducto ?? "";

    elementos.inputIdProducto.value = String(id);
    elementos.inputNombreProducto.value = nombre;
    elementos.inputPrecioProducto.value = String(precio);
    elementos.inputStockProducto.value = String(stock);
    elementos.inputCategoriaProducto.value = categoria;

    // mostrar indicador de edicion
    elementos.textoIndicadorEdicion.textContent = `Editando producto: ${nombre} (ID: ${id})`;
    elementos.indicadorEdicion.hidden = false;
    elementos.botonGuardarProducto.textContent = "Actualizar producto";
}

function limpiarFormularioProducto(elementos) {
    elementos.formularioProducto.reset();
    elementos.inputIdProducto.value = "";

    // Ocultar indicador y restaurar botón
    elementos.textoIndicadorEdicion.textContent = "";
    elementos.indicadorEdicion.hidden = true;
    elementos.botonGuardarProducto.textContent = "Guardar producto";
}

window.interfazInventario = Object.freeze({
    mostrarMensaje,
    limpiarMensaje,
    mostrarErroresFormulario,
    mostrarTablaProductos,
    rellenarFormularioProducto,
    limpiarFormularioProducto
});