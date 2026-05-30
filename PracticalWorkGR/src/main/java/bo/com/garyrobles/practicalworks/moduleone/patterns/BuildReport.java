/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo.com.garyrobles.practicalworks.moduleone.patterns;

import bo.com.garyrobles.practicalworks.moduleone.config.Constants;
import bo.com.garyrobles.practicalworks.moduleone.dto.SimpleReportDataDto;
import bo.com.garyrobles.practicalworks.moduleone.dto.SimpleReportPropertiesDto;
import bo.com.garyrobles.practicalworks.moduleone.patterns.decorator.CompressionFinalReport;
import bo.com.garyrobles.practicalworks.moduleone.patterns.decorator.EncryptionFinalReport;
import bo.com.garyrobles.practicalworks.moduleone.patterns.decorator.HeaderFinalReport;
import bo.com.garyrobles.practicalworks.moduleone.patterns.decorator.WatermarkFinalReport;
import bo.com.garyrobles.practicalworks.moduleone.structure.IFinalReport;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

/**
 *
 * @author Gary Robles
 */
@Data
public abstract class BuildReport implements Serializable {
    private SimpleReportDataDto simpleReportDataDto;
    private SimpleReportPropertiesDto simpleReportPropertiesDto;
    private IFinalReport finalReport;

    public BuildReport(SimpleReportDataDto simpleReportDataDto, SimpleReportPropertiesDto simpleReportPropertiesDto) {
        this.simpleReportDataDto = simpleReportDataDto;
        this.simpleReportPropertiesDto = simpleReportPropertiesDto;
    }
    
    public static BuildReport factory(SimpleReportDataDto simpleReportDataDto,SimpleReportPropertiesDto simpleReportPropertiesDto){
        if (simpleReportPropertiesDto.getUserType().equals(Constants.USER_TYPE_ANALYST)) {
            return new BuildAnalystReport(simpleReportDataDto,simpleReportPropertiesDto);
        }
        if (simpleReportPropertiesDto.getUserType().equals(Constants.USER_TYPE_AUDITOR)) {
            return new BuildAuditorReport(simpleReportDataDto,simpleReportPropertiesDto);
        }        
        if (simpleReportPropertiesDto.getUserType().equals(Constants.USER_TYPE_EXECUTIVE)) {
            return new BuildExecutiveReport(simpleReportDataDto,simpleReportPropertiesDto);
        }                
        return null;
    }
    
    public abstract String initStrategyByUserType();
    
    public String transformWithOptionalEnhancements(){
        if (simpleReportPropertiesDto.getOptionalTransformation().contains(Constants.DECORATOR_COMPRESS)) {
            finalReport =  new CompressionFinalReport(finalReport);
        }
        if (simpleReportPropertiesDto.getOptionalTransformation().contains(Constants.DECORATOR_ENCRYPTION)) {
            finalReport =  new EncryptionFinalReport(finalReport);
        }
        if (simpleReportPropertiesDto.getOptionalTransformation().contains(Constants.DECORATOR_HEADER)) {
            finalReport =  new HeaderFinalReport(finalReport);
        }
        if (simpleReportPropertiesDto.getOptionalTransformation().contains(Constants.DECORATOR_WATERMARK)) {
            finalReport =  new WatermarkFinalReport(finalReport);
        }
        finalReport.execute();
        return Constants.OK;
    }
    
    public String sendReport(){   
        List<SenderReport> sendersFamily = SenderReport.factory(simpleReportPropertiesDto, finalReport);
        for (SenderReport sender : sendersFamily) {
            sender.send();
        }
        return Constants.OK;
    }
    
}
