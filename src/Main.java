public class Main {
    public static void main(String[] args) {
        // 1. Prueba de Lectura desde la Base de Datos SQL (Persistencia)
        System.out.println("=== 1. LECTURA DESDE BASE DE DATOS SQL ===");
        ConexionBD.consultarCiudadanos();

        System.out.println("\n=== 2. PROCESAMIENTO EN LÓGICA DE OBJETOS (JAVA) ===");
        
        // 2. Actores y Tipo de Licencia
        Ciudadano ciudadano = new Ciudadano(1, "Ana", "López", "LOPA950101MDFXXX", "ana@email.com", "Av. Insurgentes 123", "5551234567");
        ServidorPublico operador = new ServidorPublico(10, "Carlos", "Gómez", "GOMC800505HDFYYY", "carlos@gob.mx", "EMP-459", "Ventanilla 3");
        TipoLicencia tipoA = new TipoLicencia(101, "Tipo A (Automovilista)", 3, 1040.00);

        // 3. Pago y Solicitud
        Pago pago = new Pago(201, tipoA.getCosto(), "FOL-2026-889");
        SolicitudLicencia solicitud = new SolicitudLicencia(5001, ciudadano, tipoA, pago);

        // 4. Requisitos y Documentos Adjuntos
        Requisito reqINE = new Requisito(1, "Identificación Oficial (INE)", true);
        DocumentoAdjunto docINE = new DocumentoAdjunto(1, "ine_ana.pdf", "https://docs.gob.mx/ine_ana.pdf", "PDF");
        reqINE.adjuntarDocumento(docINE);

        Requisito reqComprobante = new Requisito(2, "Comprobante de Domicilio", true);
        DocumentoAdjunto docComp = new DocumentoAdjunto(2, "domicilio_ana.jpg", "https://docs.gob.mx/domicilio_ana.jpg", "JPG");
        reqComprobante.adjuntarDocumento(docComp);

        solicitud.agregarRequisito(reqINE);
        solicitud.agregarRequisito(reqComprobante);

        // 5. Registrar Pago
        pago.registrarPago();

        // 6. Aplicar y Calificar Exámenes
        ExamenConduccion exTeorico = new ExamenConduccion(1, "Teórico");
        ExamenConduccion exPractico = new ExamenConduccion(2, "Práctico");
        
        exTeorico.calificar(9.5);
        exPractico.calificar(8.5);

        solicitud.agregarExamen(exTeorico);
        solicitud.agregarExamen(exPractico);

        // 7. Evaluación Integral y Dictaminación
        System.out.println("\n--- EVALUACIÓN DEL TRÁMITE ---");
        if (solicitud.evaluarElegibilidad()) {
            operador.dictaminarSolicitud(solicitud, "LICENCIA_EMITIDA");
        } else {
            operador.dictaminarSolicitud(solicitud, "RECHAZADO");
        }

        // 8. Consulta del Estado por el Ciudadano
        solicitud.consultarEstadoTramite(solicitud);
    }
}