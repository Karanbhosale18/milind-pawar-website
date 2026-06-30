package com.forms.appliedforms.service;

import com.forms.appliedforms.model.Registration;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class ExcelService {

    private final String SHEETDB_URL =
            "https://sheetdb.io/api/v1/5k9e6iocwdhxq";

    public void saveToExcel(Registration reg) {

        try {

            RestTemplate restTemplate = new RestTemplate();

            Map<String, Object> data = new HashMap<>();

            data.put("Full Name", reg.getFullName());
            data.put("DOB", "'" + reg.getDob()); // Excel treats as text, shows "2006-06-16"
            data.put("Age", reg.getAge());
            data.put("Gender", reg.getGender());
            data.put("Metropolitan_Municipality", reg.getMetropolitan_Municipality());
            data.put("City_Council", reg.getCity_Council());
            data.put("Education", reg.getEducation());
            data.put("Occupation", reg.getOccupation());
            data.put("Address", reg.getAddress());
            data.put("Mobile", reg.getMobile());
            data.put("WhatsApp", reg.getWhatsapp());
            data.put("Email", reg.getEmail());

            data.put("WorkedInSangh", reg.getWorkedInSangh());
            data.put("PreviousPosition", reg.getPreviousPosition());
            data.put("WorkedInOtherOrg", reg.getWorkedInOtherOrg());
            data.put("WorkStartYear", reg.getWorkStartYear());
            data.put("TotalExperience", reg.getTotalExperience());

            data.put("WorkAreas", reg.getWorkAreas()); // already combined string
            // Remove WorkAreasOther completely;
            data.put("WorkDescription", reg.getWorkDescription());
            data.put("ContactPlaces", reg.getContactPlaces());
            data.put("ActiveWorkers", reg.getActiveWorkers());

            // Store file locations
            data.put("Photo", reg.getPhotoPath());
            data.put("IdCard", reg.getIdCardPath());
            data.put("Documents", reg.getDocumentsPath());

            Map<String, Object> request = new HashMap<>();
            request.put("data", new Object[]{data});

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> entity =
                    new HttpEntity<>(request, headers);

            restTemplate.postForObject(SHEETDB_URL, entity, String.class);

        } catch (Exception e) {
            System.out.println("SheetDB Error: " + e.getMessage());
        }
    }
}
