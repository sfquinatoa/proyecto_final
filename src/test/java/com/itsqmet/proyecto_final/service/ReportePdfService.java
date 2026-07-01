package com.itsqmet.proyecto_final.service;


import com.itsqmet.proyecto_final.model.Proyecto;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import javax.swing.text.Document;

@Service
public class ReportePdfService {
    public void generarReporteProyecto (HttpServletResponse response, List<Proyecto> proyectos) trows IOException{
        Document document = new Document(PageSize.A4);
        PdfWriter.getIndtance(document, response.getOutputStream());
        document.open();


    }


}
