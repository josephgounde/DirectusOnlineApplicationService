package com.example.DirectusFormExtend.service;

import com.example.DirectusFormExtend.dto.FormDataResponseDto;
import com.itextpdf.text.Document;
import com.itextpdf.text.List;
import com.itextpdf.text.ListItem;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;


import java.io.ByteArrayOutputStream;


@Service
public class EmailServiceImpl {

    @Autowired
    private JavaMailSender mailSender;

// logic for sending simple mail with the form retrieved data
/* ----------------------------------------------------------------------------------------------------*/

//    public void sendContactFormEmail(FormDataResponseDto formData) {
//        SimpleMailMessage message = new SimpleMailMessage();
//
//        message.setFrom("djopiano@gmail.com"); // Must be the same as the configured username
//        //  message.setTo("contact@finstar-cm.com"); // The email address to receive the form data
//        message.setTo("josephgounde@gmail.com");
//        message.setSubject("New Contact Form Submission");
//
//        String emailBody = "New Job Demand Form Submission:\n\n"
//                + "Nom: " + formData.getNom() + "\n"
//                + "Prenom: " + formData.getPrenom() + "\n"
//                + "Ville de residence: " + formData.getVilleDeResidence() + "\n"
//                + "Age: " + formData.getAge() + "\n"
//                + "Tel: " + formData.getTel() + "\n"
//                + "Email: " + formData.getEmail() + "\n"
//                + "Dernier diplome: " + formData.getDernierDiplome() + "\n"
//                + "Situation matrimoniale: " + formData.getSituationMatrimoniale() + "\n"
//                + "Nombre d'enfants: " + formData.getNombreDEntants() + "\n"
//                + "A deja travaille: " + formData.getADejaTravaille() + "\n"
//                + "Dernier emploi: " + formData.getDernierEmploi() + "\n"
//                + "Nouvel emploi (jours et horaires): " + formData.getNouvelEmploiJoursEtHoraires() + "\n"
//                + "Travail hors de la ville: " + formData.getTravailHorsDeLaVille() + "\n"
//                + "Condition de travail: " + formData.getConditionDeTravail() + "\n"
//                + "Salaire souhaite: " + formData.getSalaireSouhaite() + "\n"
//                + "Salaire minimum: " + formData.getSalaireMinimum() + "\n"
//                + "Methodes de remuneration: " + formData.getMethodesDeRemuneration() + "\n"
//                + "Villes de preference: " + formData.getVillesDePreference() + "\n";
//
//        message.setText(emailBody);
//
//        mailSender.send(message);
//    }

    /* --------------------------------------------------------------------------------------------------------*/

    // logic for sending a mail with the retrieve form data as an attachment
    /* --------------------------------------------------------------------------------------------------------*/

    public void sendContactFormEmail(FormDataResponseDto formData) throws MessagingException {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true);

        message.setFrom("djopiano@gmail.com");
        message.setTo("josephgounde@gmail.com");
        message.setSubject("New Job Demand Form Submission - " + formData.getNom());

        // Create the email body text
        String emailBody = "Finstar Team,\n\nA new job demand form has been submitted. "
                + " find the details in the attached PDF document.\n\nRegards,\nYour online application service";
        message.setText(emailBody);

        // Generate the PDF as a byte array
        byte[] pdfBytes = generatePdf(formData);

        // Attach the PDF to the email
        ByteArrayResource pdfAttachment = new ByteArrayResource(pdfBytes);
        message.addAttachment("JobDemandForm_" + formData.getId() + ".pdf", pdfAttachment);

        mailSender.send(mimeMessage);
    }

    private byte[] generatePdf(FormDataResponseDto formData) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, outputStream);
            document.open();

            // Add a title
            document.add(new Paragraph("Job Demand Form Submission"));
            document.add(new Paragraph("------------------------------------"));
            document.add(new Paragraph("\n"));

            // Add all form data to the PDF
            document.add(new Paragraph("Nom et Prenom: " + formData.getNom() + " " + formData.getPrenom()));
            document.add(new Paragraph("Ville de residence: " + formData.getVilleDeResidence()));
            document.add(new Paragraph("Age: " + formData.getAge()));
            document.add(new Paragraph("Tel: " + formData.getTel()));
            document.add(new Paragraph("Email: " + formData.getEmail()));
            document.add(new Paragraph("Dernier diplome: " + formData.getDernierDiplome()));
            document.add(new Paragraph("Situation matrimoniale: " + formData.getSituationMatrimoniale()));
            document.add(new Paragraph("Nombre d'enfants: " + formData.getNombreDEntants()));
            document.add(new Paragraph("A deja travaille: " + formData.getADejaTravaille()));
            document.add(new Paragraph("Dernier emploi: " + formData.getDernierEmploi()));
            document.add(new Paragraph("Nouvel emploi (jours et horaires): "));
            if (formData.getNouvelEmploiJoursEtHoraires() != null && !formData.getNouvelEmploiJoursEtHoraires().isEmpty()) {
                for (String choice : formData.getNouvelEmploiJoursEtHoraires()) {
                    document.add(new Paragraph("- " + choice));
                }
            } else {
                document.add(new Paragraph("No choices specified."));
            }
            document.add(new Paragraph("Travail hors de la ville: " + formData.getTravailHorsDeLaVille()));
            document.add(new Paragraph("Condition de travail: " + formData.getConditionDeTravail()));
            document.add(new Paragraph("Salaire souhaite: " + formData.getSalaireSouhaite() + " FCFA"));
            document.add(new Paragraph("Salaire minimum: " + formData.getSalaireMinimum() + " FCFA"));
            document.add(new Paragraph("Methodes de remuneration: " + formData.getMethodesDeRemuneration()));
            document.add(new Paragraph("Villes de preference:"));
            // Check if the list is not null and not empty
            if (formData.getVillesDePreference() != null && !formData.getVillesDePreference().isEmpty()) {
                List orderedList = new List(List.ORDERED);
                for (String city : formData.getVillesDePreference()) {
                    orderedList.add(new ListItem(city));
                }
                document.add(orderedList);
            } else {
                document.add(new Paragraph("No cities specified."));
            }

            document.close();

        } catch (Exception e) {
            System.err.println("Error generating PDF: " + e.getMessage());
        }

        return outputStream.toByteArray();
    }

}