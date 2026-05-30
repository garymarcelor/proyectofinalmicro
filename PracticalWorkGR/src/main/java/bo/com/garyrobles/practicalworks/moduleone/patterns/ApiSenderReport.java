/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo.com.garyrobles.practicalworks.moduleone.patterns;

import bo.com.garyrobles.practicalworks.moduleone.dto.SubmissionChannelDto;
import bo.com.garyrobles.practicalworks.moduleone.structure.FinalReport;
import bo.com.garyrobles.practicalworks.moduleone.structure.IFinalReport;

/**
 *
 * @author user24
 */
public class ApiSenderReport extends SenderReport {

    public ApiSenderReport(SubmissionChannelDto submissionChannelDto, IFinalReport finalReport) {
        super(submissionChannelDto, finalReport);
    }

    @Override
    public void send() {
        System.out.println("Mail enviado: "+getFinalReport());
    }
    
}
