package com.example.LearningManagementSystem.Controller;

import com.example.LearningManagementSystem.Api.ApiResponse;
import com.example.LearningManagementSystem.Model.Certificate;
import com.example.LearningManagementSystem.Service.CertificateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/certifitate")
@RequiredArgsConstructor
public class CertificateController {

private final CertificateService certificateService;

    //get
    @GetMapping("/get")
    public ResponseEntity<?> getCertificate(){
        return ResponseEntity.status(200).body(certificateService.getCertificates());
    }

    //add
    @PostMapping("/add")
    public ResponseEntity<?> addCertificate(@RequestBody @Valid Certificate certificate, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        certificateService.addCertificate(certificate);
        return ResponseEntity.status(200).body(new ApiResponse("Certificate added"));
    }

    //update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCertificate(@PathVariable String id, @RequestBody @Valid Certificate certificate, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = certificateService.updateCertificate(id, certificate);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Certificate updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Certificate not found"));
    }

    //delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCertificate(@PathVariable String id){
        if (certificateService.deleteCertificate(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Certificate deleted"));
        } return ResponseEntity.status(400).body(new ApiResponse("Certificate not found"));

    }
    //----------------
    //verify a certificate
    @GetMapping("/verify/{id}")
    public ResponseEntity<?> verify (@PathVariable String id){
        int result = certificateService.verify(id);
        if(result == 0){
            return ResponseEntity.status(200).body(new ApiResponse("Certificate deleted"));
        }if (result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("Certificate is revoked"));

        } return ResponseEntity.status(400).body(new ApiResponse("Certificate is valid"));

    }

    //get certificates by course
    @GetMapping("/course/{courseId}")
    public ResponseEntity<?> getByCourseId(@PathVariable String courseId){
        return ResponseEntity.status(200).body(certificateService.getByCourse(courseId));
    }

    //Revoke a certificate
    @PutMapping("/revoke/{id}")
    public ResponseEntity<?> revoke (@PathVariable String id){
        if (certificateService.revoke(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Certificate revoked"));
        }return ResponseEntity.status(400).body(new ApiResponse("Certificate not found"));
    }

    //Renew certificate //todo add years range
    @PostMapping("/renew/{id}/{years}")
    public ResponseEntity<?> renew (@PathVariable String id, @PathVariable int years){
        int result = certificateService.renew(id,years);
        if (result == 0){
            return ResponseEntity.status(400).body(new ApiResponse("Certificate not found"));
        } if (result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("Certificate is revoked"));
        }
            return ResponseEntity.status(200).body(new ApiResponse("Certificate renewed"));

    }
}
