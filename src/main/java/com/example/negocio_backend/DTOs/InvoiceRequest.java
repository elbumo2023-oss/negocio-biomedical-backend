package com.example.negocio_backend.DTOs;
import lombok.*;

import java.util.List;

@Data
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class InvoiceRequest {
    private Double total;
    private String status;
    private Long clientId;
    private List<Long> serviceIds;
    private List<Long> productIds;
}