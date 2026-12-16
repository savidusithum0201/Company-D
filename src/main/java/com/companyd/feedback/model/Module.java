/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.companyd.feedback.model;

/**
 *
 * @author Sithum
 */
public class Module {
    
    private int moduleId;
    private String moduleCode;
    private String moduleName;
    
    public Module(){ //Constructor
        
    }
    
    public Module(int moduleId, String moduleCode, String moduleName){
        
        this.moduleId = moduleId;
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
    }
    
}
