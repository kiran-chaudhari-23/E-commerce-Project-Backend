package com.genie.Ecomm.service;

import com.genie.Ecomm.dto.OrderDTO;
import com.genie.Ecomm.dto.OrderItemDTO;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;


@Service
public class PdfService {

    @Autowired
    private OrderService orderService;

    public ByteArrayInputStream createPdf(Long userId, Long orderId) {
        OrderDTO order = orderService.getOrderByUserAndOrderId(userId, orderId);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document();

        // Formatter to show only hour and minute (24-hour format)
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm a");

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Title
            //Font & size select keli aahe only
            Font titleFont1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            Font titleFont= FontFactory.getFont(FontFactory.HELVETICA,16);

            //Yat te line print keli aahe for ex - apna jsa java adv made kela tas
            Paragraph title1 = new Paragraph("SHOPIFY | Premium eCommerce", titleFont1);
            title1.setAlignment(Element.ALIGN_CENTER);
            document.add(title1);
            document.add(new Paragraph("\n"));
            //same second title
            Paragraph title = new Paragraph("User Order Summary", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph("\n"));

            //He tar information print keli aahe DB madun value ghetaly aahe
            document.add(new Paragraph("Order ID: " + order.getId()));
            document.add(new Paragraph("Email: " + order.getEmail()));
            document.add(new Paragraph("Customer: " + order.getUserName()));
            document.add(new Paragraph("Total: ₹" + order.getTotalAmount()));


            // Format and add date with only hours and minutes show honya sathi kela object and call this method
            String formattedDateTime = sdf.format(order.getOrderDate());
            document.add(new Paragraph("Date: " + formattedDateTime));

            document.add(new Paragraph("Items:"));

            for (OrderItemDTO item : order.getOrderItems()) {
                document.add(new Paragraph(" - " + item.getProductName()
                        + ", Qty: " + item.getQuantity()
                        + ", Price: ₹" + item.getProductPrice()));
            }

            //End line
            Paragraph end= new Paragraph("\n------------- Thank You For Shopping By Shopify -------------\n");
            end.setAlignment(Element.ALIGN_CENTER);
            document.add(end );


            document.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ByteArrayInputStream(out.toByteArray());
    }

}
