package com.forms.appliedforms.service;

import com.forms.appliedforms.model.Registration;
import com.forms.appliedforms.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;


@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository repository;

    private String uploadDir = "C:\\Users\\bhosa\\Downloads\\milind-pawar-fullstack 2\\milind-pawar-fullstack\\backend-final\\appliedforms\\uploads";

    

    public Registration saveRegistration(
            Registration reg,
            MultipartFile photo,
            MultipartFile idCard,
            MultipartFile[] documents
    ) throws Exception {

        // 1️⃣ Create base uploads folder
        File baseDir = new File(uploadDir);
        if (!baseDir.exists()) baseDir.mkdirs();

        // 2️⃣ Create folder with user's name
        String folderName = reg.getFullName()
                .trim()
                .replaceAll("\\s+", "_")
                .replaceAll("[^a-zA-Z0-9_]", "");

        File userFolder = new File(baseDir, folderName);
        if (!userFolder.exists()) userFolder.mkdirs();

        // ---------------- PHOTO ----------------
        if (photo != null && !photo.isEmpty()) {
            String ext = photo.getOriginalFilename()
                    .substring(photo.getOriginalFilename().lastIndexOf("."));
            String fileName = "photo" + ext;
            File saveFile = new File(userFolder, fileName);
            photo.transferTo(saveFile);
            reg.setPhotoPath(userFolder.getName() + File.separator + fileName);
        }

        // ---------------- ID CARD ----------------
        if (idCard != null && !idCard.isEmpty()) {
            String ext = idCard.getOriginalFilename()
                    .substring(idCard.getOriginalFilename().lastIndexOf("."));
            String fileName = "idcard" + ext;
            File saveFile = new File(userFolder, fileName);
            idCard.transferTo(saveFile);
            reg.setIdCardPath(userFolder.getName() + File.separator + fileName);
        }

        // ---------------- DOCUMENTS ----------------
        if (documents != null && documents.length > 0) {
            StringBuilder docs = new StringBuilder();
            int count = 1;

            for (MultipartFile file : documents) {
                if (!file.isEmpty()) {
                    String ext = file.getOriginalFilename()
                            .substring(file.getOriginalFilename().lastIndexOf("."));
                    String fileName = "document" + count + ext;
                    File saveFile = new File(userFolder, fileName);
                    file.transferTo(saveFile);

                    docs.append(userFolder.getName())
                        .append(File.separator)
                        .append(fileName)
                        .append(",");

                    count++;
                }
            }

            if (docs.length() > 0) docs.setLength(docs.length() - 1);

            reg.setDocumentsPath(docs.toString());
        }

        // 4️⃣ Save registration to database
        Registration saved = repository.save(reg);
        
        return saved;
 }
}
