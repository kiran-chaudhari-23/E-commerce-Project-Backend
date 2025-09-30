package com.genie.Ecomm.controller;

import com.genie.Ecomm.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("/orders")
public class PdfController {

    @Autowired
    private PdfService pdfService;

    @GetMapping("/pdf/{userId}/{orderId}")
    public ResponseEntity<InputStreamResource> downloadOrderPdf(
            @PathVariable Long userId,
            @PathVariable Long orderId) {

        ByteArrayInputStream bis = pdfService.createPdf(userId, orderId);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "inline; filename=order_" + orderId + ".pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(bis));
    }


}
