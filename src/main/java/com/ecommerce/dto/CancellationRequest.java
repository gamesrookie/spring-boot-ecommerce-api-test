
package com.ecommerce.dto;

import javax.validation.constraints.*;
import java.util.List;

public class CancellationRequest {

    @NotNull
    private String orderId;

    @NotEmpty
    @Size(min = 1, max = 100)
    private List<String> lineItems;

    @NotBlank
    @Size(max = 500)
    private String cancellationReason;

    @NotBlank
    @Email
    private String requestedBy;

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public List<String> getLineItems() { return lineItems; }
    public void setLineItems(List<String> lineItems) { this.lineItems = lineItems; }

    public String getCancellationReason() { return cancellationReason; }
    public void setCancellationReason(String cancellationReason) { this.cancellationReason = cancellationReason; }

    public String getRequestedBy() { return requestedBy; }
    public void setRequestedBy(String requestedBy) { this.requestedBy = requestedBy; }
}
