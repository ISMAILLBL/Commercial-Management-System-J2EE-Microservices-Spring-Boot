package com.example.demo.service;

import com.example.demo.dto.CommandeResponseDTO;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import org.springframework.stereotype.Service;

import java.io.FileOutputStream;

@Service
public class PdfService {

    public String generateFacture(CommandeResponseDTO cmd) {

        String fileName = "facture_commande_" + cmd.getCodeCmd() + ".pdf";

        try {
            Document document = new Document();
            PdfWriter.getInstance(
                    document,
                    new FileOutputStream("factures/" + fileName)
            );

            document.open();

            Font titleFont =
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);

            document.add(new Paragraph("FACTURE DE COMMANDE", titleFont));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Code Commande : " + cmd.getCodeCmd()));
            document.add(new Paragraph("Client : " + cmd.getClient()));
            document.add(new Paragraph("Code Produit : " + cmd.getCodePdt()));
            document.add(new Paragraph("Quantité Commandée : " + cmd.getQteCmd()));
            document.add(new Paragraph("Date Commande : " + cmd.getDateCmd()));
            document.add(new Paragraph(" "));

            if (cmd.getMessage() != null) {
                document.add(new Paragraph(
                        "Message : " + cmd.getMessage()
                ));
            }

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Merci pour votre commande."));

            document.close();

            return fileName;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erreur lors de la génération du PDF", e
            );
        }
    }
}
