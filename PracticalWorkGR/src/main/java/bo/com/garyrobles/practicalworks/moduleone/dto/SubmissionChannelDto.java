/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo.com.garyrobles.practicalworks.moduleone.dto;

import java.io.Serializable;
import java.util.List;
import lombok.Data;

/**
 *
 * @author user24
 */
@Data
public class SubmissionChannelDto implements Serializable {
    /**
     * Paràmetros a usar por el tipo de envìo, mails, carpetas, urls, o lo que vaya a usar un nuevo método de envío
     */
    private List<ParametroDto> submissionParameters;
    
    /**
     *  Tipo de envìo: CORREO, CARPETA, API
     * 
     */
    private String type;
    
}
