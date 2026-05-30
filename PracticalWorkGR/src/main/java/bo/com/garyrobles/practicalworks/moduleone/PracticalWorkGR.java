/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package bo.com.garyrobles.practicalworks.moduleone;

import bo.com.garyrobles.practicalworks.moduleone.config.Constants;
import bo.com.garyrobles.practicalworks.moduleone.dto.ParametroDto;
import bo.com.garyrobles.practicalworks.moduleone.dto.SimpleReportDataDto;
import bo.com.garyrobles.practicalworks.moduleone.dto.SimpleReportPropertiesDto;
import bo.com.garyrobles.practicalworks.moduleone.dto.SubmissionChannelDto;
import bo.com.garyrobles.practicalworks.moduleone.patterns.BuildReport;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author user24
 */
public class PracticalWorkGR {

    public static void main(String[] args) {
        System.out.println("Iniciando");
        SimpleReportDataDto simpleReportDataDto = new SimpleReportDataDto();
        simpleReportDataDto.setReportName("MI PRIMER REPORTE");
        simpleReportDataDto.setReportSimpleTextContent("Mi contenido de reporte, texto largo");
        SimpleReportPropertiesDto simpleReportPropertiesDto = new SimpleReportPropertiesDto();
        simpleReportPropertiesDto.setFormatReport("PDF");
        System.out.println("Parametros opcionales");
        List<String> optionalTransformation = new ArrayList<>();
        optionalTransformation.add("COMPRESSION");
        optionalTransformation.add("ENCABEZADO");
        simpleReportPropertiesDto.setOptionalTransformation(optionalTransformation);
        System.out.println("Métodos de envío de reporte");
        List<SubmissionChannelDto> enviosNotificaciones = new ArrayList<>();
        SubmissionChannelDto sub =  new SubmissionChannelDto();
        sub.setType("CORREO");
        List<ParametroDto> correoProp = new ArrayList<>();
        ParametroDto param = new ParametroDto();
        param.setName("DESTINATARIO");
        param.setValue("garymarcelorobles@gmail.com");
        correoProp.add(param);
        sub.setSubmissionParameters(correoProp);
        enviosNotificaciones.add(sub);        
        SubmissionChannelDto subApi =  new SubmissionChannelDto();
        subApi.setType("API");
        List<ParametroDto> correoPropApi = new ArrayList<>();
        ParametroDto paramApi = new ParametroDto();
        paramApi.setName("ENDPOINT");
        paramApi.setValue("https://apicorreo.com.bo/enviaremailconadjunto");
        correoPropApi.add(paramApi);
        subApi.setSubmissionParameters(correoPropApi);
        enviosNotificaciones.add(subApi);
        simpleReportPropertiesDto.setSubmissionChannel(enviosNotificaciones);
        System.out.println("Seteando Tipo de usuario");
        simpleReportPropertiesDto.setUserType(Constants.USER_TYPE_AUDITOR);
        System.out.println("Fabricando instancia de reporte correcta segun configuracion");
        BuildReport instanceBuilder = BuildReport.factory(simpleReportDataDto, simpleReportPropertiesDto);
        System.out.println("Ejecutando estrategia");
        instanceBuilder.initStrategyByUserType();
        System.out.println("Transformacion con parametros opcionales");
        instanceBuilder.transformWithOptionalEnhancements();
        System.out.println("Enviando reporte");
        instanceBuilder.sendReport();
        System.out.println("FIN app");
    }
}
