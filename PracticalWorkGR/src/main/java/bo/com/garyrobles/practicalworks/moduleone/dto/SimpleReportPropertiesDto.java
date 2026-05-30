/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo.com.garyrobles.practicalworks.moduleone.dto;

import java.util.List;
import lombok.Data;

/**
 *
 * @author Gary RObles
 */
@Data
public class SimpleReportPropertiesDto {
    /**
     * formato de reporte de salida: PDF, EXCEL o CSV
     */
    private String formatReport;
    /**
     * tipos de canales de envío de reportes, se puede enviar a más de uno.
     */
    private List<SubmissionChannelDto> submissionChannel;
    
    /**
     * Tipo de usuario para estrategia: EJECUTIVO, AUDITOR, ANALISTA
     */
    private String userType;
    
    
    /**
     * TransformacionesOpcionales: ENCABEZADO, MARCAAUGUA, COMPRESION o CIFRADO
     */
    private List<String> optionalTransformation;
    
}
