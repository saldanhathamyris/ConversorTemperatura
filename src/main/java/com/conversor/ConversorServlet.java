package com.conversor;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/converter")
public class ConversorServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String tipo = request.getParameter("tipo");
        String tempStr = request.getParameter("temperatura").replace(",", ".");
        double temperatura = Double.parseDouble(tempStr);
        double resultado = 0;

        if ("C_TO_F".equals(tipo)) {
            resultado = ((temperatura * 9) / 5) + 32;
        } else if ("F_TO_C".equals(tipo)) {
            resultado = ((temperatura - 32) * 5) / 9;
        }

        // Remove ".0" se o resultado for inteiro exato (ex: 212 ou 100)
        String resultadoFormatado = (resultado % 1 == 0)
                ? String.format("%.0f", resultado)
                : String.format("%.2f", resultado);

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='pt-BR'><head><meta charset='UTF-8'><title>Resultado</title></head><body>");
            out.println("<h1>Resultado da Conversão</h1>");
            out.println("<p>Valor convertido: <strong id='resultado'>" + resultadoFormatado + "</strong></p>");
            out.println("<a href='index.html'>Voltar</a>");
            out.println("</body></html>");
        }
    }
}