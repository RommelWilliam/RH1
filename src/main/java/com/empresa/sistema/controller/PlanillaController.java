package com.empresa.sistema.controller;

import com.empresa.sistema.entity.Planilla;
import com.empresa.sistema.repository.PlanillaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;


@Controller
public class PlanillaController {

    @Autowired
    private PlanillaRepository planillaRepository;

    @GetMapping("/jefe/planilla/pdf")
public void descargarPdf(HttpServletResponse response)
        throws IOException, DocumentException {

    response.setContentType("application/pdf");

    response.setHeader(
            "Content-Disposition",
            "attachment; filename=planilla.pdf");

    List<Planilla> planillas =
            planillaRepository.findAll();

    Document document = new Document();

    PdfWriter.getInstance(
            document,
            response.getOutputStream());

    document.open();

    Font titulo =
            FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD,
                    18);

    document.add(
            new Paragraph(
                    "REPORTE DE PLANILLA",
                    titulo));

    document.add(new Paragraph(" "));

    PdfPTable tabla = new PdfPTable(8);

    tabla.addCell("Empleado");
    tabla.addCell("DUI");
    tabla.addCell("Salario");
    tabla.addCell("AFP");
    tabla.addCell("ISSS");
    tabla.addCell("Renta");
    tabla.addCell("Descuentos");
    tabla.addCell("Neto");

    for (Planilla p : planillas) {

        tabla.addCell(p.getNombreEmpleado());

        tabla.addCell(p.getDui());

        tabla.addCell(
                String.valueOf(
                        p.getSalarioBase()));

        tabla.addCell(
                String.valueOf(
                        p.getAfp()));

        tabla.addCell(
                String.valueOf(
                        p.getIsss()));

        tabla.addCell(
                String.valueOf(
                        p.getRenta()));

        tabla.addCell(
                String.valueOf(
                        p.getTotalDescuentos()));

        tabla.addCell(
                String.valueOf(
                        p.getSalarioNeto()));
    }

    document.add(tabla);

    document.close();
}












    @GetMapping("/jefe/planilla")
    public String planilla(Model model) {

        model.addAttribute(
                "planillas",
                planillaRepository.findAll());

        return "jefe/planilla";
    }

    @PostMapping("/jefe/planilla/guardar")
    public String guardar(

            @RequestParam String nombreEmpleado,
            @RequestParam String dui,
            @RequestParam Double salarioBase) {

        Planilla p = new Planilla();

        double afp = salarioBase * 0.0725;
        double isss = salarioBase * 0.03;

        double renta = calcularRenta(salarioBase);

        double total = afp + isss + renta;

        double neto = salarioBase - total;

        p.setNombreEmpleado(nombreEmpleado);
        p.setDui(dui);

        p.setSalarioBase(salarioBase);

        p.setAfp(afp);
        p.setIsss(isss);
        p.setRenta(renta);

        p.setTotalDescuentos(total);

        p.setSalarioNeto(neto);

        planillaRepository.save(p);

        return "redirect:/jefe/planilla";
    }

    private double calcularRenta(double salario) {

        if (salario <= 472.00) {
            return 0;
        }

        if (salario <= 895.24) {
            return ((salario - 472.00) * 0.10) + 17.67;
        }

        if (salario <= 2038.10) {
            return ((salario - 895.24) * 0.20) + 60.00;
        }

        return ((salario - 2038.10) * 0.30) + 288.57;
    }
}