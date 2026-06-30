package com.forms.appliedforms.controller;

import com.forms.appliedforms.model.Registration;
import com.forms.appliedforms.service.ExcelService;
import com.forms.appliedforms.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import jakarta.mail.internet.MimeMessage;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class RegistrationController {

    @Autowired
    private RegistrationService service;

    @Autowired
    private ExcelService excelService;

    @Autowired
    private JavaMailSender mailSender;

    private String uploadDir = "C:\\Users\\bhosa\\Downloads\\milind-pawar-fullstack 2\\milind-pawar-fullstack\\backend-final\\appliedforms\\uploads";

    private static final String ADMIN_EMAIL = "megacityregistration@gmail.com";

    @PostMapping("/register")
    public Map<String, Object> register(
            Registration registration,
            @RequestParam("photo") MultipartFile photo,
            @RequestParam("idCard") MultipartFile idCard,
            @RequestParam(value = "documents", required = false) MultipartFile[] documents,
            @RequestParam(value = "workAreasCombined", required = false) String workAreasCombined
    ) {
        Map<String, Object> res = new HashMap<>();

        try {
            // ✅ Set the combined work areas directly from frontend
            registration.setWorkAreas(workAreasCombined != null ? workAreasCombined : "");

            // Save registration and uploaded files
            Registration savedReg = service.saveRegistration(registration, photo, idCard, documents);

            // Save to SheetDB
            excelService.saveToExcel(savedReg);

            // Send email to admin
            sendAdminEmail(savedReg);

            res.put("success", true);
            res.put("message", "Form submitted successfully. Admin has been notified.");
        } catch (Exception e) {
            e.printStackTrace();
            res.put("success", false);
            res.put("message", e.getMessage());
        }

        return res;
    }
    
    @PostMapping("/contact")
public Map<String, Object> contact(@RequestBody Map<String,String> data){

    Map<String,Object> res = new HashMap<>();

    try{

        String name = data.get("name");
        String email = data.get("email");
        String mobile = data.get("mobile");
        String message = data.get("message");

        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        helper.setTo(ADMIN_EMAIL);
        helper.setSubject(name);

        String body =
                "<h3>Someone is excited to get involved with us! Here are the details:</h3>" +
                "<p><b>Name:</b> "+name+"</p>" +
                "<p><b>Email:</b> "+email+"</p>" +
                "<p><b>Mobile:</b> "+mobile+"</p>" +
                "<p><b>Message:</b> "+message+"</p>";

        helper.setText(body,true);

        mailSender.send(mimeMessage);

        res.put("success",true);
        res.put("message","Email sent successfully");

    }catch(Exception e){
    e.printStackTrace();
    res.put("success",false);
    res.put("message",e.getMessage());
}

    return res;
}


    private void sendAdminEmail(Registration registration) throws Exception {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(ADMIN_EMAIL);
        helper.setSubject(registration.getFullName());
        StringBuilder sb = new StringBuilder();
        sb.append("<p><b>पूर्ण नाव:</b> ").append(registration.getFullName()).append("</p>");
        sb.append("<p><b>जन्म तारीख:</b> ").append(registration.getDob()).append("</p>");
        sb.append("<p><b>वय:</b> ").append(registration.getAge()).append("</p>");
        sb.append("<p><b>लिंग:</b> ").append(registration.getGender()).append("</p>");
        sb.append("<p><b>निवडलेली महानगरपालिका:</b> ").append(registration.getMetropolitan_Municipality()).append("</p>");
        sb.append("<p><b>निवडलेली नगरपरिषद:</b> ").append(registration.getCity_Council()).append("</p>");
        sb.append("<p><b>शैक्षणिक पात्रता:</b> ").append(registration.getEducation()).append("</p>");
        sb.append("<p><b>व्यवसाय:</b> ").append(registration.getOccupation()).append("</p>");
        sb.append("<p><b>संपूर्ण पत्ता:</b> ").append(registration.getAddress()).append("</p>");
        sb.append("<p><b>मोबाईल नंबर:</b> ").append(registration.getMobile()).append("</p>");
        sb.append("<p><b>व्हाट्सअप नंबर:</b> ").append(registration.getWhatsapp()).append("</p>");
        sb.append("<p><b>ई-मेल आयडी:</b> ").append(registration.getEmail()).append("</p>");
        sb.append("<p><b>आपण ऑल इंडिया बंजारा सेवा संघात काम केले आहे का:</b> ").append(registration.getWorkedInSangh()).append("</p>");
        sb.append("<p><b>केले असल्यास - पूर्वीचे किंवा सध्याचे पद:</b> ").append(registration.getPreviousPosition()).append("</p>");
        sb.append("<p><b>इतर बंजारा संघटना/ राजकीय पक्षात काम केले आहे का:</b> ").append(registration.getWorkedInOtherOrg()).append("</p>");
        sb.append("<p><b>कामाची सुरुवात वर्ष:</b> ").append(registration.getWorkStartYear()).append("</p>");
        sb.append("<p><b>एकूण सामाजिक कामांचा अनुभव (वर्षात):</b> ").append(registration.getTotalExperience()).append("</p>");
        sb.append("<p><b>सामाजिक कामाचे मुख्य क्षेत्र:</b> ").append(registration.getWorkAreas()).append("</p>");
        sb.append("<p><b>विविध संघटनात केलेले काम:</b> ").append(registration.getWorkDescription()).append("</p>");
        sb.append("<p><b>तुमच्या महानगरपालिका / नगरपरिषद यांत किती ठिकाणी तुमचा संपर्क आहे?:</b> ").append(registration.getContactPlaces()).append("</p>");
        sb.append("<p><b>तुमच्यासोबत कार्यरत असलेल्या कार्यकर्त्यांची संख्या:</b> ").append(registration.getActiveWorkers()).append("</p>");
    

        helper.setText(sb.toString(), true);

        // Attach files
        if (registration.getPhotoPath() != null) {
            File photoFile = new File(uploadDir + File.separator + registration.getPhotoPath());
            if (photoFile.exists()) helper.addAttachment(photoFile.getName(), photoFile);
        }
        if (registration.getIdCardPath() != null) {
            File idFile = new File(uploadDir + File.separator + registration.getIdCardPath());
            if (idFile.exists()) helper.addAttachment(idFile.getName(), idFile);
        }
        if (registration.getDocumentsPath() != null) {
            String[] docs = registration.getDocumentsPath().split(",");
            for (String docPath : docs) {
                File docFile = new File(uploadDir + File.separator + docPath.trim());
                if (docFile.exists()) helper.addAttachment(docFile.getName(), docFile);
            }
        }

        mailSender.send(message);
    }
}