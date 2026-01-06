package com.damian.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
    name = "product-service",
    url = "${product-service.url}"
)
public interface ProductClient {

    @PutMapping("/products/{id}/decreaseStock")
    void decreaseStock(@PathVariable("id") Long productId,
                       @RequestParam("quantity") int quantity);
}
