package br.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** Responde na raiz da aplicacao: http://localhost:8080/demo/ */
@WebServlet("")
public class SomaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String a = req.getParameter("a");
        String b = req.getParameter("b");

        String resultado = "";
        // Na primeira visita os parametros nao existem: mostra so o formulario
        if (a != null && b != null) {
            try {
                // Valida os numeros e pega o resultado
                Long.parseLong(a.trim());
                Long.parseLong(b.trim());
                resultado = "<h2>Resultado: Hello world</h2>";
            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resultado = "<p>Digite dois números inteiros válidos.</p>";
            }
        }

        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().write("""
                <!DOCTYPE html>
                <html lang="pt-BR">
                <head>
                  <meta charset="UTF-8">
                  <meta name="viewport" content="width=device-width, initial-scale=1">
                  <title>Soma</title>
                  <style>
                    body { font-family: sans-serif; max-width: 640px; margin: 48px auto; padding: 0 16px; }
                    label { display: block; margin-bottom: 12px; }
                    input, button { font-size: 1rem; padding: 6px 10px; }
                  </style>
                </head>
                <body>
                  <h1>Somar dois números</h1>
                  <form method="get">
                    <label>Primeiro número: <input type="number" name="a" required></label>
                    <label>Segundo número: <input type="number" name="b" required></label>
                    <button>Somar</button>
                  </form>
                  %s
                </body>
                </html>
                """.formatted(resultado));
    }
}
