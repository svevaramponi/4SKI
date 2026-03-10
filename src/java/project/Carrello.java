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
import java.io.BufferedReader;
import java.util.ArrayList;
/**
 *
 * @author sveva
 */
@WebServlet(name = "Carrello", urlPatterns = {"/carrello"})
public class Carrello extends HttpServlet {

   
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
        PrintWriter out = response.getWriter();
        FileBridge bridgeCarrello = new FileBridge("carrello");
        String jsonCarrello = bridgeCarrello.get("nome", "carrello1");
        out.println(jsonCarrello);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Jsonb jb = JsonbBuilder.create();
        
        // Caricamento carrello esistente o creazione nuovo
        Lista carrello;
        FileBridge bridgeCarrello = new FileBridge("carrello");
        String jsonCarrello = bridgeCarrello.get("nome", "carrello1");
        
        if(jsonCarrello == null){
            carrello = new Lista("carrello1", new ArrayList<>(), 0.0f);
        } else {
            carrello = jb.fromJson(jsonCarrello, Lista.class);
        }

        ArrayList<Articolo> articoli = new ArrayList<>();
        articoli.addAll(carrello.getArticoli());
        
        // --- AGGIUNTA PRODOTTO DAL CATALOGO ---
        String cliccato = request.getParameter("Aggiungi");
        if(cliccato != null){
            int id = Integer.parseInt(cliccato);
            String taglia = request.getParameter("taglia_" + id);
            
            // Se la taglia non è selezionata, ricarica l'index
            if(taglia == null || taglia.equals("-")){
                response.sendRedirect("index.jsp");
                return;
            }

            String qtaS = request.getParameter("qta_" + id);
            if(qtaS == null || qtaS.equals("")){
                qtaS = "1";
            }
            int qta = Integer.parseInt(qtaS);

            FileBridge bridge = new FileBridge("catalogo");
            String jsonArticolo = bridge.get("id", id);
            
            Articolo articolo = jb.fromJson(jsonArticolo, Articolo.class);
            articolo.setTaglia(taglia);
            articolo.setQuantita(qta);
            
            boolean found = false;
            for(int i = 0; i < articoli.size(); i++){
                Articolo a = articoli.get(i);
                if(a.getId() == id && a.getTaglia().equals(taglia)){
                    found = true;
                    a.setQuantita(a.getQuantita() + qta);
                    break;
                }
            }

            if(!found){
                articoli.add(articolo);
            }
        }
        
        // --- AGGIUNTA EVENTO ---
        String eventoCliccato = request.getParameter("iscriviti");
        if (eventoCliccato != null) {
            //Modifica Sveva 07/03: ho solo convertito in intero
            int id = Integer.parseInt(eventoCliccato);
            FileBridge bridgeEvento = new FileBridge("eventi");
            String jsonEvento = bridgeEvento.get("id", id);
            

            Articolo evento = jb.fromJson(jsonEvento, Articolo.class);
            evento.setQuantita(1);
            evento.setTaglia("S");
            articoli.add(evento);
        }


        carrello.setArticoli(articoli);
        carrello.updateTotal();

        String jsonCarrelloNew = jb.toJson(carrello);
        if(jsonCarrello == null){
            bridgeCarrello.add(jsonCarrelloNew);
        } else {
            bridgeCarrello.update("nome", "carrello1", jsonCarrelloNew);
        }

        response.sendRedirect("index.jsp");
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int cancId = Integer.parseInt(request.getParameter("id"));
        String cancTaglia = request.getParameter("taglia");
        String action = request.getParameter("action");
        
        FileBridge bridgeCarrello = new FileBridge("carrello");
        String jsonCarrello = bridgeCarrello.get("nome", "carrello1");
        Jsonb jb = JsonbBuilder.create();
        Lista carrello = jb.fromJson(jsonCarrello, Lista.class);
        
        ArrayList<Articolo> articoli = carrello.getArticoli();
        Articolo toRemove = null;
        
        for(int i=0; i<articoli.size(); i++){
            Articolo articolo = articoli.get(i);
            if(articolo.getId() == cancId && articolo.getTaglia().equals(cancTaglia)){
                int nuovaQta = articolo.getQuantita() - 1;
                
                if ("delete".equals(action)) {
                    toRemove = articolo;
                } else if ("remove".equals(action) && nuovaQta <= 0) {
                    toRemove = articolo;
                } else {
                    articolo.setQuantita(nuovaQta);
                }
                break;
            }
        }
        
        if (toRemove != null) {
            articoli.remove(toRemove);
        }
        
        carrello.updateTotal();
        jsonCarrello = jb.toJson(carrello);
        bridgeCarrello.update("nome", "carrello1", jsonCarrello);
    }
    
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int modId = Integer.parseInt(request.getParameter("id"));
        String modTaglia = request.getParameter("taglia");
                
        FileBridge bridgeCarrello = new FileBridge("carrello");
        String jsonCarrello = bridgeCarrello.get("nome", "carrello1");
        Jsonb jb = JsonbBuilder.create();
        
        Lista carrello = jb.fromJson(jsonCarrello, Lista.class);
        ArrayList<Articolo> articoli = carrello.getArticoli();
        
        for(int i=0; i<articoli.size(); i++){
            Articolo articolo = articoli.get(i);
            if(articolo.getId() == modId && articolo.getTaglia().equals(modTaglia)){
                articolo.setQuantita(articolo.getQuantita() + 1);
                break;
            }    
        }
        
        carrello.updateTotal();
        jsonCarrello = jb.toJson(carrello);
        bridgeCarrello.update("nome", "carrello1", jsonCarrello);
    }
}

