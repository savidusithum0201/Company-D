package com.companyd.feedback.model;

import jakarta.persistence.*;

@Entity
@Table(name = "modules")
public class Module {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long moduleId;

    @Column(nullable = false, unique = true)
    private String moduleCode;

    @Column(nullable = false)
    private String moduleName;

    private int level;
    private String licName;
    private String licEmail;

    public Module() {
    }

    public Module(String moduleCode, String moduleName,
                  int level, String licName, String licEmail) {
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
        this.level = level;
        this.licName = licName;
        this.licEmail = licEmail;
    }

    public Long getModuleId() {
        return moduleId;
    }

    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getLicName() {
        return licName;
    }

    public void setLicName(String licName) {
        this.licName = licName;
    }

    public String getLicEmail() {
        return licEmail;
    }

    public void setLicEmail(String licEmail) {
        this.licEmail = licEmail;
    }
}