package com.companyd.feedback.model;

/**
 * Stores feedback report information.
 */
public class Report {

    private String moduleCode;
    private String semester;
    private String lecturerCode;
    private String filePath;

    public Report(String moduleCode, String semester,
                  String lecturerCode) {

        this.moduleCode = moduleCode;
        this.semester = semester;
        this.lecturerCode = lecturerCode;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public String getSemester() {
        return semester;
    }

    public String getLecturerCode() {
        return lecturerCode;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {

        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException(
                    "File path cannot be empty");
        }

        this.filePath = filePath;
    }
}