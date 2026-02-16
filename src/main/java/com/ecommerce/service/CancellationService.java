
package com.ecommerce.service;

import org.springframework.stereotype.Service;
import com.ecommerce.dto.*;

@Service
public class CancellationService {

    public CancellationResponse cancelOrder(CancellationRequest request) {
        return new CancellationResponse("CANCELLED", request.getOrderId());
    }
}
