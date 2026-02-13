package com.example.demo.client;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.ProduitPrixDTO;
import com.example.demo.dto.TousCommandesDTO;

@Component
public class CommercialClient {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String BASE_URL = "http://localhost:8082/commercial";

    // Récupérer les produits (nom + prix)
    public List<ProduitPrixDTO> getAllProduits() {

        ProduitPrixDTO[] produits = restTemplate.getForObject(
                BASE_URL + "/produits/all",
                ProduitPrixDTO[].class
        );

        return Arrays.asList(produits);
    }

    // Ajouter une commande
    public void addCommande(TousCommandesDTO commande) {

        restTemplate.postForObject(
                BASE_URL + "/commandes/add",
                commande,
                Void.class
        );
    }
}
