/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo.com.garyrobles.practicalworks.moduleone.patterns;


import bo.com.garyrobles.practicalworks.moduleone.config.Constants;
import bo.com.garyrobles.practicalworks.moduleone.dto.SimpleReportPropertiesDto;
import bo.com.garyrobles.practicalworks.moduleone.dto.SubmissionChannelDto;

import bo.com.garyrobles.practicalworks.moduleone.structure.IFinalReport;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

/**
 *
 * @author Gary Robles
 */
@Data
public abstract class SenderReport implements Serializable {

    private SubmissionChannelDto submissionChannelDto;
    private IFinalReport finalReport;

    public SenderReport(SubmissionChannelDto submissionChannelDto, IFinalReport finalReport) {
        this.submissionChannelDto = submissionChannelDto;
        this.finalReport = finalReport;
    }

    public static List<SenderReport> factory(SimpleReportPropertiesDto simpleReportPropertiesDto, IFinalReport finalReport){
        List<SenderReport> senders = new ArrayList<>();
        for (SubmissionChannelDto submissionChannelDto : simpleReportPropertiesDto.getSubmissionChannel()) {
            if (submissionChannelDto.getType().equals(Constants.SENDER_TYPE_MAIL)) {
                MailSenderReport se = new MailSenderReport(submissionChannelDto, finalReport);
                senders.add(se);
                continue;
            }
            if (submissionChannelDto.getType().equals(Constants.SENDER_TYPE_FOLDER)) {
                FolderSenderReport se = new FolderSenderReport(submissionChannelDto, finalReport);
                senders.add(se);
                continue;
            }
            if (submissionChannelDto.getType().equals(Constants.SENDER_TYPE_API)) {
                ApiSenderReport se = new ApiSenderReport(submissionChannelDto, finalReport);
                senders.add(se);
                continue;
            }
            
        }
        return senders;
        
    }
    
    public abstract void send();
    
}
