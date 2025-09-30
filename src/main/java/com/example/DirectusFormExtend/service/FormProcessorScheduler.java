package com.example.DirectusFormExtend.service;

import com.example.DirectusFormExtend.dto.DirectusResponseDto;
import com.example.DirectusFormExtend.dto.FormDataResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class FormProcessorScheduler {

    @Autowired
    private DirectusApiService directusApiService;

    @Autowired
    private EmailServiceImpl emailServiceImpl;

    // Use the cron expression from application.properties
    @Scheduled(cron = "${directus.polling.cron}")
    public void processNewForms() {
        try {
            DirectusResponseDto response = directusApiService.getNewFormData();
            if (response != null && response.getData() != null) {
                for (FormDataResponseDto formData : response.getData()) {
                    System.out.println("Processing new form submission from: " + formData.getEmail());
                    emailServiceImpl.sendContactFormEmail(formData);

                    // Mark the form data as processed in Directus
                    directusApiService.markAsProcessed(formData.getId());
                }
            }
        } catch (Exception e) {
            System.err.println("Failed to process forms: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
