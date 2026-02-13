package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.client.*;
import com.example.demo.dto.*;
import com.example.demo.entity.commandes;
import com.example.demo.repository.CommandeRepository;

@Service
public class CommandeService {

	private final PdfService pdfService;
	private final CommandeRepository commandeRepository;
    private final StockClient stockClient;
    private final CommercialClient commercialClient;

    

    public CommandeService(PdfService pdfService, CommandeRepository commandeRepository, StockClient stockClient,
			CommercialClient commercialClient) {
		super();
		this.pdfService = pdfService;
		this.commandeRepository = commandeRepository;
		this.stockClient = stockClient;
		this.commercialClient = commercialClient;
	}



	public CommandeResponseDTO passerCommande(CommandeRequestDTO request) {

        // Vérifier stock
        List<StockDTO> stocks = stockClient.getAllStock();

        StockDTO stock = stocks.stream()
                .filter(s -> s.getCodePdt().equals(request.getCodePdt()))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Produit introuvable en stock"));

        if (stock.getQtePdt() < request.getQteCmd()) {
            throw new RuntimeException("Stock insuffisant");
        }

        // Mettre à jour stock
        stockClient.updateStock(request.getCodePdt(), request.getQteCmd());

        // Sauvegarde locale
        commandes cmd = new commandes();
        cmd.setClient(request.getClient());
        cmd.setCodePdt(request.getCodePdt());
        cmd.setQteCmd(request.getQteCmd());
        cmd.setDateCmd(LocalDate.now());

        commandes saved = commandeRepository.save(cmd);

        // Envoyer au microservice commercial
        TousCommandesDTO dto = new TousCommandesDTO();
        dto.setCodeCmd(saved.getCodeCmd());
        dto.setClient(saved.getClient());
        dto.setCodePdt(saved.getCodePdt());
        dto.setQteCmd(saved.getQteCmd());
        dto.setDateCmd(saved.getDateCmd());

        commercialClient.addCommande(dto);

        // Réponse
        CommandeResponseDTO response = new CommandeResponseDTO();
        response.setCodeCmd(saved.getCodeCmd());
        response.setClient(saved.getClient());
        response.setCodePdt(saved.getCodePdt());
        response.setQteCmd(saved.getQteCmd());
        response.setDateCmd(saved.getDateCmd());
        response.setMessage("Commande créée avec succès");

        pdfService.generateFacture(response);
        
        
        return response;
    }
}
