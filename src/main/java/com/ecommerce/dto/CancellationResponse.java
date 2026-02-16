
package com.ecommerce.dto;

import java.time.Instant;
import java.util.UUID;

public class CancellationResponse {

    private String status;
    private String cancellationId;
    private String orderId;
    private Instant processedAt;
    private String externalReference;

    public CancellationResponse(String status, String orderId) {
        this.status = status;
        this.orderId = orderId;
        this.cancellationId = UUID.randomUUID().toString();
        this.processedAt = Instant.now();
        this.externalReference = "EXT-" + System.currentTimeMillis();
    }

    public String getStatus() { return status; }
    public String getCancellationId() { return cancellationId; }
    public String getOrderId() { return orderId; }
    public Instant getProcessedAt() { return processedAt; }
    public String getExternalReference() { return externalReference; }
}
