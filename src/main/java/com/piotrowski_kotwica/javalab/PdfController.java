package com.piotrowski_kotwica.javalab;

import org.springframework.stereotype.Controller;
import com.itextpdf.html2pdf.ConverterProperties;
import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.io.IOException;
import com.itextpdf.io.source.ByteArrayOutputStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Objects;

@Controller
public class PdfController {
    @Autowired
    ServletContext servletContext;

    private final TemplateEngine templateEngine;

    public PdfController(TemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public ResponseEntity<?> makePDF(int type, HttpServletRequest request, HttpServletResponse response, int operationNumber, String filename) throws IOException {
        String orderHtml = "";

        // zabezpieczenie przeciw próbie wygenerowania dokumentu bez zalogowania
        if (ClientController.loggedClient != null) {
            // podjęcie odpowiednich działań w zależności od typu generowanego dokumentu - 1 dla listy rat do spłaty, 2 dla potwierdzenia wykonania przelewu
            if(type == 1) {
                WebContext context = new WebContext(request, response, servletContext);
                context.setVariable("clientRaty", ClientController.loggedClientRaty);
                orderHtml = templateEngine.process("PdfTemplates\\pobierzRaty", context);
            }
            if(type == 2) {
                OperationsHistory tempOperation = null;

                // wyszukuje w historii klienta odpowiedniej transakcji, której potwierdzenie ma zostać wygenerowane
                for (OperationsHistory operation : ClientController.loggedClientHistory) {
                    if (Objects.equals(operationNumber, operation.getOperationNumber())) {
                        tempOperation = operation;
                        break;
                    }
                }

                // w razie niepowodzenia w wyszukaniu transakcji, dalsze wykonanie metody jest przerywane i sygnalizowane odpowiednim komunikatem
                if(tempOperation == null) {
                    return ResponseEntity.ok("Mie znaleziono transakcji o podanym numerze. Jeśli problem będzie się powtarzał skonsultuj się z oddziałem banku!");
                }

                WebContext context = new WebContext(request, response, servletContext);
                context.setVariable("operation", tempOperation);
                orderHtml = templateEngine.process("PdfTemplates\\pobierzPotwierdzenie", context);
            }

            // utworzenie strumienia danych dla pliku po konwersji
            ByteArrayOutputStream targetStream = new ByteArrayOutputStream();

            // tworzenie obiektu właściwości konwersji i ustawienie bazowego adresu URL
            ConverterProperties propertiesOfConversion = new ConverterProperties();
            propertiesOfConversion.setBaseUri("http://localhost:8080");

            // konwersja dokumentu HTML do strumienia danych
            HtmlConverter.convertToPdf(orderHtml, targetStream, propertiesOfConversion);
            byte[] streamBytesArray = targetStream.toByteArray();

            // wysłanie wygenerowanego, gotowego do pobrania dokumentu PDF
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(streamBytesArray);
        }

        return ResponseEntity.ok("Nie masz uprawnień do tej sekcji!");
    }

    @RequestMapping(path = "/downloadRatyPdf")
    public ResponseEntity<?> downloadRatyPDF(HttpServletRequest request, HttpServletResponse response) throws IOException {
        return makePDF(1, request, response, 0, "harmonogram_rat");
    }

    @RequestMapping(path = "/downloadPotwierdzenieTransakcji")
    public ResponseEntity<?> downloadPotwierdzenieTransakcji(@RequestParam("operationNumber") int id, HttpServletRequest request, HttpServletResponse response) throws IOException {
        return makePDF(2, request, response, id, "potwierdzenie_transakcji_nr" + id);
    }
}