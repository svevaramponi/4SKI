/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package project;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
/**
 *
 * @author sveva
 */
@WebServlet(name = "DatiUtente", urlPatterns = {"/DatiUtente"})
public class DatiUtente extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    
        String nomeUtente = request.getParameter("utente");
        String password = request.getParameter("password");

        if (nomeUtente == null || nomeUtente.isEmpty()) {
            nomeUtente = "Utente";
        }

        Jsonb jb = JsonbBuilder.create();
        FileBridge bridgeUtente = new FileBridge("utenti");
        ArrayList<String> listaUtenti = bridgeUtente.list();

        Utente utenteTrovato = null;


        for (String u : listaUtenti) {
            Utente temp = jb.fromJson(u, Utente.class);
            if (temp != null && nomeUtente.equals(temp.getNomeUtente())) {
                utenteTrovato = temp;
                break; 
            }
        }

        
        if (utenteTrovato != null) {
           
            if (utenteTrovato.getPassword().equals(password)) {
                request.setAttribute("nome", nomeUtente);
                request.getRequestDispatcher("index.jsp").forward(request, response);
            } else {
                
                request.setAttribute("errore", "Password errata!");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } else {
            
            Utente nuovo = new Utente(nomeUtente, password);
            bridgeUtente.add(jb.toJson(nuovo));

            request.setAttribute("nome", nomeUtente);
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

  
    
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    
}