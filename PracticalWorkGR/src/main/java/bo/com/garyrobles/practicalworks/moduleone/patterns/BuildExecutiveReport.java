/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo.com.garyrobles.practicalworks.moduleone.patterns;

import bo.com.garyrobles.practicalworks.moduleone.config.Constants;
import bo.com.garyrobles.practicalworks.moduleone.dto.SimpleReportDataDto;
import bo.com.garyrobles.practicalworks.moduleone.dto.SimpleReportPropertiesDto;

/**
 *
 * @author user24
 */
public class BuildExecutiveReport extends BuildReport {

    public BuildExecutiveReport(SimpleReportDataDto simpleReportDataDto, SimpleReportPropertiesDto simpleReportPropertiesDto) {
        super(simpleReportDataDto, simpleReportPropertiesDto);
    }

    @Override
    public String initStrategyByUserType() {
        System.out.println("Estrategia para Executive");
        return Constants.OK;
    }
}
