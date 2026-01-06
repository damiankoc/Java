package com.damian.order_service.service;

import com.damian.order_service.dto.*;
import com.damian.order_service.entity.*;
import com.damian.order_service.repository.*;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final LigneCommandeRepository ligneCommandeRepository;

    // ---------------------
    // US 3.3 — CREATE ORDER
    // ---------------------
    public OrderDto createOrder(CreateOrderRequest request) {

        Commande commande = Commande.builder()
                .idClient(request.getClientId())
                .date(LocalDateTime.now())
                .statut("CREATED")
                .montantTotal(BigDecimal.ZERO)
                .build();

        Commande saved = commandeRepository.save(commande);

        return OrderDto.builder()
                .id(saved.getId())
                .clientId(saved.getIdClient())
                .date(saved.getDate())
                .status(saved.getStatut())
                .totalAmount(saved.getMontantTotal())
                .lines(Collections.emptyList())
                .build();
    }

    // --------------------------------
    // US 3.4 — ADD LINE TO ORDER
    // --------------------------------
    @Transactional
    public OrderLineDto addOrderLine(Long orderId, AddOrderLineRequest request) {

        if (request.getQuantity() == null || request.getQuantity() <= 0)
            throw new IllegalArgumentException("Quantity must be > 0");

        Commande commande = commandeRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        BigDecimal unitPrice = new BigDecimal(request.getUnitPrice());

        LigneCommande ligne = LigneCommande.builder()
                .idProduit(request.getProductId())
                .quantite(request.getQuantity())
                .prixUnitaire(unitPrice)
                .commande(commande)
                .build();

        ligneCommandeRepository.save(ligne);

        // recalcul du montant total
        BigDecimal total = commande.getLignes().stream()
                .map(l -> l.getPrixUnitaire().multiply(BigDecimal.valueOf(l.getQuantite())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        commande.setMontantTotal(total);
        commandeRepository.save(commande);

        return OrderLineDto.builder()
                .id(ligne.getId())
                .productId(ligne.getIdProduit())
                .quantity(ligne.getQuantite())
                .unitPrice(ligne.getPrixUnitaire())
                .build();
    }

    // ------------------------------
    // US 3.5 — GET ORDER DETAILS
    // ------------------------------
    public OrderDto getOrder(Long id) {
        Commande c = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        var linesDto = c.getLignes().stream()
                .map(l -> OrderLineDto.builder()
                        .id(l.getId())
                        .productId(l.getIdProduit())
                        .quantity(l.getQuantite())
                        .unitPrice(l.getPrixUnitaire())
                        .build()
                )
                .collect(Collectors.toList());

        return OrderDto.builder()
                .id(c.getId())
                .clientId(c.getIdClient())
                .date(c.getDate())
                .status(c.getStatut())
                .totalAmount(c.getMontantTotal())
                .lines(linesDto)
                .build();
    }

    // ------------------------------
    // US 3.6 — GET ALL ORDERS
    // ------------------------------
    public Page<OrderDto> getAllOrders(Pageable pageable) {

        return commandeRepository.findAll(pageable)
                .map(c -> OrderDto.builder()
                        .id(c.getId())
                        .clientId(c.getIdClient())
                        .date(c.getDate())
                        .status(c.getStatut())
                        .totalAmount(c.getMontantTotal())
                        .lines(null)
                        .build()
                );
    }
}
