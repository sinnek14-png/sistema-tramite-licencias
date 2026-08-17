public class Main {
    public static void main(String[] args) {
        // Probar conexión a SQL y lectura de datos
        ConexionDB.consultarCiudadanos();
        // Flujo orientado a objetos existente...
        System.out.println("\n--- INICIANDO TRÁMITE POO ---");
        
        // 1. Actores y Tipo de Licencia
        Ciudadano ciudadano = new Ciudadano(1, "Ana", "López", "LOPA950101MDFXXX", "ana@email.com", "Av. Insurgentes 123", "5551234567");
        System.out.println("Objeto Java creado para: " + ciudadano.obtenerNombreCompleto());
        ServidorPublico operador = new ServidorPublico(10, "Carlos", "Gómez", "GOMC800505HDFYYY", "carlos@gob.mx", "EMP-459", "Ventanilla 3");
        TipoLicencia tipoA = new TipoLicencia(101, "Tipo A (Automovilista)", 3, 1040.00);

        // 2. Pago y Solicitud
        Pago pago = new Pago(201, tipoA.getCosto(), "FOL-2026-889");
        SolicitudLicencia solicitud = new SolicitudLicencia(5001, ciudadano, tipoA, pago);

        // 3. Requisitos y Documentos Adjuntos
        Requisito reqINE = new Requisito(1, "Identificación Oficial (INE)", true);
        DocumentoAdjunto docINE = new DocumentoAdjunto(1, "ine_ana.pdf", "https://docs.gob.mx/ine_ana.pdf", "PDF");
        reqINE.adjuntarDocumento(docINE);

        Requisito reqComprobante = new Requisito(2, "Comprobante de Domicilio", true);
        DocumentoAdjunto docComp = new DocumentoAdjunto(2, "domicilio_ana.jpg", "https://docs.gob.mx/domicilio_ana.jpg", "JPG");
        reqComprobante.adjuntarDocumento(docComp);

        solicitud.agregarRequisito(reqINE);
        solicitud.agregarRequisito(reqComprobante);

        // 4. Registrar Pago
        pago.registrarPago();

        // 5. Aplicar Exámenes
        ExamenConduccion exTeorico = new ExamenConduccion(1, "Teórico");
        ExamenConduccion exPractico = new ExamenConduccion(2, "Práctico");
        
        exTeorico.calificar(9.5);
        exPractico.calificar(8.5);

        solicitud.agregarExamen(exTeorico);
        solicitud.agregarExamen(exPractico);

        // 6. Evaluación Final
        System.out.println("\n--- EVALUACIÓN DEL TRÁMITE ---");
        if (solicitud.evaluarElegibilidad()) {
            operador.dictaminarSolicitud(solicitud, "LICENCIA_EMITIDA");
        } else {
            operador.dictaminarSolicitud(solicitud, "RECHAZADO");
        }
    }
}