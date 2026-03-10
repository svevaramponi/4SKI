<%-- 
    Document   : index
    Created on : 7 mar 2026, 09:04:48
    Author     : sveva
--%>

<%@page import="project.Articolo"%>
<%@page import="jakarta.json.bind.JsonbBuilder"%>
<%@page import="jakarta.json.bind.Jsonb"%>
<%@page import="java.io.InputStreamReader"%>
<%@page import="java.io.BufferedReader"%>
<%@page import="java.net.HttpURLConnection"%>
<%@page import="java.net.URL"%>
<%@page import="project.Lista"%>
<%@page import="project.FileBridge"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.net.*, java.io.*, jakarta.json.bind.JsonbBuilder, jakarta.json.bind.Jsonb, project.Articolo"           
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>4SKI</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <nav>
            <img>
            <ul>
                <li> <button class="paginaProd" onclick="mostraProdotti()">Prodotti</button></li>
                <li> <button class="paginaEventi" onclick="mostraEventi()">Eventi</button></li>
            </ul>
            <div>
            <%
                FileBridge bridgeCarrello = new FileBridge("carrello");
                String jsonCarrello = bridgeCarrello.get("nome", "carrello1");
                int quantitaTotale = 0;
                if(jsonCarrello != null){
                    Jsonb jb = JsonbBuilder.create();
                    Lista carrello = jb.fromJson(jsonCarrello, Lista.class);
                    for(Articolo a : carrello.getArticoli()){
                        quantitaTotale += a.getQuantita();
                    }
                }
                
                String nome = (String) request.getAttribute("nome");
                if (nome == null) {
                    nome = "Login";
                }
                
                
                %>
                <button id="btnLogin" onclick="location.href='login.jsp'"><%= nome %></button>
                <button id="btn1" onclick="location.href='carrello.jsp'">Carrello (<span> <%= quantitaTotale %> </span>)</button>
            </div>
        </nav>
        <%-- FORM corretto per inviare i dati al servlet Carrello --%>

        <form action="carrello" method="POST">
        <table id="prodotti">
            
                <%
                    URL url = new URL("http://localhost:8080/4SKI/catalogo");
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    BufferedReader reader = new BufferedReader(
                                        new InputStreamReader(conn.getInputStream()));
                    Jsonb jb = JsonbBuilder.create();
                    String line="";
                    while( (line = reader.readLine()) != null ){
                        Articolo art = jb.fromJson(line, Articolo.class);
                        out.println("<tr>");
                        out.println("<td>"+art.getId()+"</td>");
                        out.println("<td><img src=\""+art.getImage()+"\"></td>");
                        out.println("<td class='nomeProd'>"+art.getNome()+"</td>");
                        out.println("<td>"+art.getDescrizione()+"</td>");
                        out.println("<td class='prezzo'>"+art.getPrezzo()+" &euro;</td>");
                %>
                <td>
                    <div>
                        <label>Taglia</label>
                        <select name="taglia_<%= art.getId() %>" id="taglia_<%= art.getId() %>">
                            <option value="-">Seleziona</option>
                            <option value="S">S</option>
                            <option value="M">M</option>
                            <option value="L">L</option>
                        </select>
                            <br>
                        <label>Quantità</label>
                        <input id="qta_<%= art.getId() %>" name="qta_<%= art.getId() %>" type="number" min="1" max="5" value="1">
                    </div>
                </td>
                <%
                        out.println("<td><button onclick=\"return alertTaglia('taglia_" + art.getId() + "')\" type='submit' name='Aggiungi' value='"+art.getId()+"'>Aggiungi</button></td>");

                        out.println("</tr>");
                    }
                %>
        </table>
        <div id = "eventi" style="display: none">
            <img src="assets/eventi/locandina1.png" alt="immagine non disponibile"/>
            <button class="iscriviti" type="submit"  name="iscriviti" value=13>Iscriviti</button>
        </div>
        </form>
        <script src="js/script.js"></script>
    </body>
</html>