package com.telecom.system.services.PdfInvoiceService;


import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import com.telecom.system.model.BillingModels.Invoice;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.ByteArrayOutputStream;

@Service
public class PdfInvoiceService {

    private final TemplateEngine templateEngine;

    public PdfInvoiceService(TemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public byte[] generateInvoicePdf(Invoice invoice) {
        Context context = new Context();
        context.setVariable("invoice", invoice);

        String html = templateEngine.process("invoice-template", context);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfRendererBuilder builder = new PdfRendererBuilder();
        builder.useFastMode();
        builder.withHtmlContent(html, null);
        builder.toStream(outputStream);

        try {
            builder.run();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF", e);
        }

        return outputStream.toByteArray();
    }
}