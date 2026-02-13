package com.example.demo.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.CommandeRequestDTO;
import com.example.demo.dto.CommandeResponseDTO;
import com.example.demo.service.CommandeService;


@RestController
@RequestMapping("/commandes")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @PostMapping("/add")
    public ResponseEntity<CommandeResponseDTO> passerCommande(
            @RequestBody CommandeRequestDTO request) {

        return ResponseEntity.ok(
                commandeService.passerCommande(request)
        );
    }
    
    @GetMapping("/facture/{codeCmd}")
    public ResponseEntity<Resource> getFacture(@PathVariable Long codeCmd) throws IOException {

        String fileName = "facture_commande_" + codeCmd + ".pdf";
        Path path = Paths.get("factures").resolve(fileName);

        if (!Files.exists(path)) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + fileName + "\"")
                .body(resource);
    }

}
