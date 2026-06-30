package com.forms.appliedforms.model;

import jakarta.persistence.*;

@Entity
@Table(name="applied_form")
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="full_name")
    private String fullName;

    @Column(name="dob")
    private String dob;

    @Column(name="age")
    private Integer age;

    @Column(name="gender")
    private String gender;

    @Column(name="Metropolitan_Municipality")
    private String Metropolitan_Municipality;
    
    @Column(name="City_Council")
    private String City_Council;

    @Column(name="education")
    private String education;

    @Column(name="occupation")
    private String occupation;

    @Column(name="address", length=2000)
    private String address;

    @Column(name="mobile")
    private String mobile;

    @Column(name="whatsapp")
    private String whatsapp;

    @Column(name="email")
    private String email;

    @Column(name="worked_in_sangh")
    private String workedInSangh;

    @Column(name="previous_position")
    private String previousPosition;

    @Column(name="worked_in_other_org")
    private String workedInOtherOrg;

    @Column(name="work_start_year")
    private Integer workStartYear;

    @Column(name="total_experience")
    private Integer totalExperience;

    @Column(name="work_areas", length=1000)
    private String workAreas;

    @Column(name="work_description", length=2000)
    private String workDescription;

    @Column(name="contact_areas")
    private Integer contactPlaces;

    @Column(name="active_workers")
    private Integer activeWorkers;

    @Column(name="photo_path")
    private String photoPath;

    @Column(name="id_card_path")
    private String idCardPath;

    @Column(name="documents_path", length=2000)
    private String documentsPath;

    @Column(name="work_areas_other")
    private String workAreasOther;

    public String getWorkAreasOther() { return workAreasOther; }
    public void setWorkAreasOther(String workAreasOther) { this.workAreasOther = workAreasOther; }

    
    // -------- GETTERS AND SETTERS --------
    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getMetropolitan_Municipality() { return Metropolitan_Municipality; }
    public void setMetropolitan_Municipality(String Metropolitan_Municipality) { this.Metropolitan_Municipality = Metropolitan_Municipality; }
    public String getCity_Council() { return City_Council; }
    public void setCity_Council(String City_Council) { this.City_Council = City_Council; }
    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public String getWhatsapp() { return whatsapp; }
    public void setWhatsapp(String whatsapp) { this.whatsapp = whatsapp; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getWorkedInSangh() { return workedInSangh; }
    public void setWorkedInSangh(String workedInSangh) { this.workedInSangh = workedInSangh; }
    public String getPreviousPosition() { return previousPosition; }
    public void setPreviousPosition(String previousPosition) { this.previousPosition = previousPosition; }
    public String getWorkedInOtherOrg() { return workedInOtherOrg; }
    public void setWorkedInOtherOrg(String workedInOtherOrg) { this.workedInOtherOrg = workedInOtherOrg; }
    public Integer getWorkStartYear() { return workStartYear; }
    public void setWorkStartYear(Integer workStartYear) { this.workStartYear = workStartYear; }
    public Integer getTotalExperience() { return totalExperience; }
    public void setTotalExperience(Integer totalExperience) { this.totalExperience = totalExperience; }
    public String getWorkAreas() { return workAreas; }
    public void setWorkAreas(String workAreas) { this.workAreas = workAreas; }
    public String getWorkDescription() { return workDescription; }
    public void setWorkDescription(String workDescription) { this.workDescription = workDescription; }
    public Integer getContactPlaces() { return contactPlaces; }
    public void setContactPlaces(Integer contactPlaces) { this.contactPlaces = contactPlaces; }
    public Integer getActiveWorkers() { return activeWorkers; }
    public void setActiveWorkers(Integer activeWorkers) { this.activeWorkers = activeWorkers; }
    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }
    public String getIdCardPath() { return idCardPath; }
    public void setIdCardPath(String idCardPath) { this.idCardPath = idCardPath; }
    public String getDocumentsPath() { return documentsPath; }
    public void setDocumentsPath(String documentsPath) { this.documentsPath = documentsPath; }

    // -------- OPTIONAL HELPER METHODS FOR FILE URLS --------
    @Transient
    public String getPhotoUrl() {
        return photoPath != null ? "http://localhost:8080/uploads/" + photoPath.replace("\\", "/") : "";
    }

    @Transient
    public String getIdCardUrl() {
        return idCardPath != null ? "http://localhost:8080/uploads/" + idCardPath.replace("\\", "/") : "";
    }

    @Transient
    public String getDocumentsUrls() {
        if (documentsPath != null && !documentsPath.isEmpty()) {
            String[] docs = documentsPath.split(",");
            StringBuilder sb = new StringBuilder();
            for (String doc : docs) {
                sb.append("http://localhost:8080/uploads/")
                  .append(doc.replace("\\", "/"))
                  .append(",");
            }
            if (sb.length() > 0) sb.setLength(sb.length() - 1);
            return sb.toString();
        }
        return "";
    }
}

