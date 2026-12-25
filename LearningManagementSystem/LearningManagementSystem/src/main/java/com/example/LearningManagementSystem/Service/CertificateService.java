package com.example.LearningManagementSystem.Service;

import com.example.LearningManagementSystem.Model.Certificate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CertificateService {

    private final ArrayList<Certificate> certificates = new ArrayList<>();

    //find Certificate by id
    public Certificate findById(String id) {
        for (Certificate certificate : certificates) {
            if (certificate.getId().equalsIgnoreCase(id)) {
                return certificate;
            }
        }
        return null;
    }

    //get
    public ArrayList<Certificate> getCertificates() {
        return certificates;
    }

    //add //todo improve logic to check about details before add
    public void addCertificate(Certificate certificate){
        certificates.add(certificate);
    }

    //update
    public boolean updateCertificate(String id, Certificate certificate) {
        for (int i = 0; i < certificates.size(); i++) {
            if (certificates.get(i).getId().equalsIgnoreCase(id)) {
                certificates.set(i, certificate);
                return true;
            }
        }
        return false;
    }

    //delete
    public boolean deleteCertificate(String id) {
        for (int i = 0; i < certificates.size(); i++) {
            if (certificates.get(i).getId().equalsIgnoreCase(id)) {
                certificates.remove(i);
                return true;
            }
        }
        return false;
    }

    //----------------

    //verify a certificate //todo maybe add getExpiryDate to check
public int verify(String id){
        Certificate  certificate = findById(id);
        if (certificate == null){
            return 0;
        }
        if (certificate.getStatus().equals("Revoked")){
            return 1;
        }
        return 3;
}

    //get certificates by course
    public ArrayList<Certificate> getByCourse(String courseId) {
        ArrayList<Certificate> result = new ArrayList<>();
        for (Certificate certificate : certificates) {
            if (certificate.getCourseId().equalsIgnoreCase(courseId)) {
                result.add(certificate);
            }
        }
        return result;
    }

    //Revoke a certificate
    public boolean revoke(String id){
        Certificate certificate = findById(id);
        if (certificate == null){
            return false;
        }
        certificate.setStatus("Revoked");
        return true;
    }

    //Renew certificate //todo add Expiry Date
    public int renew (String id, int years){
        Certificate certificate = findById(id);
        if (certificate == null){
            return 0;
        }
        if (certificate.getStatus().equals("Revoked")){
            return 1;
        }
        if (years < 1 || years > 5){
            return 2;
        }
        return 3;
    }
}
