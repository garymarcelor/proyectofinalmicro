/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo.com.garyrobles.practicalworks.moduleone.patterns.decorator;

import bo.com.garyrobles.practicalworks.moduleone.structure.FinalReport;
import bo.com.garyrobles.practicalworks.moduleone.structure.IFinalReport;
import java.io.Serializable;
import lombok.Data;

/**
 *
 * @author Gary Robles
 */
@Data
public class HeaderFinalReport implements Serializable, IFinalReport{
    private IFinalReport wraper;
    
    public HeaderFinalReport(IFinalReport wraper) {
        this.wraper = wraper;
    }
    
    public void execute(){
        wraper.execute();
        System.err.println("Añadiendo wraper HEADER sobre: "+wraper);    
    }

    @Override
    public void setting(FinalReport data) {
        setting(data);
    }
    
}
