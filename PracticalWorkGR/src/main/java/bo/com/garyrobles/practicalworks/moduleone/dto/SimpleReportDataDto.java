/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo.com.garyrobles.practicalworks.moduleone.dto;

import java.io.Serializable;
import lombok.Data;

/**
 *
 * @author Gary Robles
 */
@Data
public class SimpleReportDataDto implements Serializable {
    /**
     * NOmbre del reporte
     */
    private String reportName;
    /**
     * COntenido en texto del reporte
     */
    private String reportSimpleTextContent;
}
