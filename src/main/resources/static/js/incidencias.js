'use strict';

// =========================================
// REFERENCIAS A ELEMENTOS HTML
// =========================================

const tablaIncidencias = document.getElementById('tablaIncidencias');

const filtroEstado = document.getElementById('filtroEstado');

const totalIncidencias = document.getElementById('totalIncidencias');
const incidenciasAbiertas = document.getElementById('incidenciasAbiertas');
const incidenciasEnCurso = document.getElementById('incidenciasEnCurso');
const incidenciasCerradas = document.getElementById('incidenciasCerradas');

const mensajeError = document.getElementById('mensajeError');
const mensajeExito = document.getElementById('mensajeExito');

const modalIncidencia = document.getElementById('modalIncidencia');
const formularioIncidencia = document.getElementById('formularioIncidencia');

const btnNuevaIncidencia = document.getElementById('btnNuevaIncidencia');
const btnCerrarModal = document.getElementById('btnCerrarModal');
const btnCancelar = document.getElementById('btnCancelar');

// =========================================
// CONSTANTES
// =========================================

const API_INCIDENCIAS = '/api/incidencias';

const ESTADOS = {
    1: 'ABIERTA',
    2: 'EN_CURSO',
    3: 'CERRADA'
};

const PRIORIDADES = {
    1: 'BAJA',
    2: 'MEDIA',
    3: 'ALTA'
};

// =========================================
// INICIALIZACIÓN
// =========================================

document.addEventListener('DOMContentLoaded', () => {
    cargarIncidencias();

    filtroEstado.addEventListener('change', cargarIncidencias);

    btnNuevaIncidencia.addEventListener('click', abrirModal);
    btnCerrarModal.addEventListener('click', cerrarModal);
    btnCancelar.addEventListener('click', cerrarModal);

    formularioIncidencia.addEventListener('submit', crearIncidencia);
});

// =========================================
// CONSULTAR INCIDENCIAS
// =========================================

async function cargarIncidencias() {

    ocultarMensajes();

    tablaIncidencias.innerHTML = `
        <tr>
            <td colspan="6" class="sin-resultados">
                Cargando incidencias...
            </td>
        </tr>
    `;

    const estado = filtroEstado.value;

    let url = API_INCIDENCIAS;

    if (estado !== '') {
        url += `?estado=${encodeURIComponent(estado)}`;
    }

    try {

        const respuesta = await fetch(url);

        if (!respuesta.ok) {
            throw new Error('No se pudieron consultar las incidencias.');
        }

        const incidencias = await respuesta.json();

        pintarIncidencias(incidencias);

    } catch (error) {

        tablaIncidencias.innerHTML = `
            <tr>
                <td colspan="6" class="sin-resultados">
                    No se han podido cargar las incidencias.
                </td>
            </tr>
        `;

        mostrarError(
            'No ha sido posible conectar con el servidor. Comprueba que la API está disponible.'
        );

        actualizarContadores([]);

        console.error('Error al consultar incidencias:', error);
    }
}

// =========================================
// PINTAR TABLA
// =========================================

function pintarIncidencias(incidencias) {

    actualizarContadores(incidencias);

    if (incidencias.length === 0) {

        tablaIncidencias.innerHTML = `
            <tr>
                <td colspan="6" class="sin-resultados">
                    No hay incidencias para mostrar.
                </td>
            </tr>
        `;

        return;
    }

    tablaIncidencias.innerHTML = '';

    incidencias.forEach(incidencia => {

        const fila = document.createElement('tr');

        const usuario = incidencia.usuarioAsignadoNombre || 'Sin asignar';

        const fecha = formatearFecha(incidencia.fechaCreacion);

        const prioridadCodigo = incidencia.prioridadCodigo;
        const estadoCodigo = incidencia.estadoCodigo;

        fila.innerHTML = `
            <td>${incidencia.id}</td>

            <td>${escaparHTML(incidencia.titulo)}</td>

            <td>
                <span class="etiqueta ${obtenerClasePrioridad(prioridadCodigo)}">
                    ${escaparHTML(incidencia.prioridadDescripcion || PRIORIDADES[prioridadCodigo] || 'Desconocida')}
                </span>
            </td>

            <td>
                <span class="etiqueta ${obtenerClaseEstado(estadoCodigo)}">
                    ${escaparHTML(incidencia.estadoDescripcion || ESTADOS[estadoCodigo] || 'Desconocido')}
                </span>
            </td>

            <td>${escaparHTML(fecha)}</td>

            <td>${escaparHTML(usuario)}</td>
        `;

        tablaIncidencias.appendChild(fila);
    });
}

// =========================================
// ACTUALIZAR CONTADORES
// =========================================

function actualizarContadores(incidencias) {

    totalIncidencias.textContent = incidencias.length;

    incidenciasAbiertas.textContent =
        incidencias.filter(i => i.estadoCodigo === 1).length;

    incidenciasEnCurso.textContent =
        incidencias.filter(i => i.estadoCodigo === 2).length;

    incidenciasCerradas.textContent =
        incidencias.filter(i => i.estadoCodigo === 3).length;
}

// =========================================
// CLASES VISUALES
// =========================================

function obtenerClasePrioridad(codigo) {

    const clases = {
        1: 'prioridad-baja',
        2: 'prioridad-media',
        3: 'prioridad-alta'
    };

    return clases[codigo] || '';
}

function obtenerClaseEstado(codigo) {

    const clases = {
        1: 'estado-abierta',
        2: 'estado-curso',
        3: 'estado-cerrada'
    };

    return clases[codigo] || '';
}

// =========================================
// FORMATEAR FECHA
// =========================================

function formatearFecha(fecha) {

    if (!fecha) {
        return '-';
    }

    const fechaConvertida = new Date(fecha);

    if (Number.isNaN(fechaConvertida.getTime())) {
        return '-';
    }

    return new Intl.DateTimeFormat('es-ES', {
        dateStyle: 'short',
        timeStyle: 'short'
    }).format(fechaConvertida);
}

// =========================================
// EVITAR INYECCIÓN HTML
// =========================================

function escaparHTML(valor) {

    return String(valor)
        .replaceAll('&', '&amp;')
        .replaceAll('<', '&lt;')
        .replaceAll('>', '&gt;')
        .replaceAll('"', '&quot;')
        .replaceAll("'", '&#039;');
}

// =========================================
// MODAL
// =========================================

function abrirModal() {

    ocultarMensajes();

    formularioIncidencia.reset();

    modalIncidencia.showModal();
}

function cerrarModal() {

    modalIncidencia.close();
}

// =========================================
// CREAR INCIDENCIA
// =========================================

async function crearIncidencia(evento) {

    evento.preventDefault();

    ocultarMensajes();

    const titulo = document.getElementById('titulo').value.trim();

    const descripcion = document.getElementById('descripcion').value.trim();

    const prioridad = Number(document.getElementById('prioridad').value);

    const usuarioSeleccionado =
        document.getElementById('usuarioAsignadoId').value;

    const incidencia = {
        titulo: titulo,
        descripcion: descripcion,
        prioridad: prioridad,
        usuarioAsignadoId: usuarioSeleccionado === ''
            ? null
            : Number(usuarioSeleccionado)
    };

    try {

        const respuesta = await fetch(API_INCIDENCIAS, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(incidencia)
        });

        if (!respuesta.ok) {

            let mensaje = 'No se pudo crear la incidencia.';

            try {
                const error = await respuesta.json();
                mensaje = error.mensaje || mensaje;
            } catch {
                // Se conserva el mensaje genérico.
            }

            throw new Error(mensaje);
        }

        cerrarModal();

        mostrarExito('La incidencia se ha creado correctamente.');

        filtroEstado.value = '';

        await cargarIncidencias();

        mostrarExito('La incidencia se ha creado correctamente.');

    } catch (error) {

        mostrarError(error.message);

        console.error('Error al crear incidencia:', error);
    }
}

// =========================================
// MENSAJES
// =========================================

function mostrarError(mensaje) {

    mensajeError.textContent = mensaje;
    mensajeError.classList.remove('oculto');

    mensajeExito.classList.add('oculto');
}

function mostrarExito(mensaje) {

    mensajeExito.textContent = mensaje;
    mensajeExito.classList.remove('oculto');

    mensajeError.classList.add('oculto');
}

function ocultarMensajes() {

    mensajeError.classList.add('oculto');
    mensajeExito.classList.add('oculto');
}