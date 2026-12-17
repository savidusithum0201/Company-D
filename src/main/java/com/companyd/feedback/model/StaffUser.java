/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.companyd.feedback.model;

/**
 *
 * @author sanhi
 */
public abstract class StaffUser {
    private String userId;
    private String name;
    private String email;
    private String passwordHash;

    public abstract boolean login(String password);
}