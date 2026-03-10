<%-- 
    Document   : carrello
    Created on : 7 mar 2026, 09:03:31
    Author     : sveva
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"
import="java.net.*, java.io.*, project.*, java.util.*, 
jakarta.json.bind.JsonbBuilder, jakarta.json.bind.Jsonb"         
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Carrello</title>
        <link rel="stylesheet" href="css/style.css">
      <style> 
          /*ho aggiunto un body e zoom per ridurre la dimensione del carrello*/
    body {
        zoom: 0.65;
    }
    table, table th, table td{
        border: solid 1px;
        border-collapse: collapse;
    }
    input{
        width: 50px;
    }
</style>
       
        <script>
         function update(id, taglia, event){

            let url = location.protocol + '//' + location.host + location.pathname;
            location.assign(url+"?update="+id+"&taglia="+taglia+"&qta="+event.target.value);
        }
            
        function removeItem(id, taglia){
            fetch('carrello?id=' + id + '&taglia=' + taglia + '&action=remove', {
                method: 'DELETE'
            })
            .then(response => {
                if(response.ok){
                    location.reload();
                }else{
                    alert("Errore nella rimozione");
                }
            });
        }
        
        function addItem(id, taglia){
            fetch('carrello?id=' + id + '&taglia=' + taglia, {
                method: 'PUT'
            })
            .then(response => {
                if(response.ok){
                    location.reload();
                }else{
                    alert("Errore nell'aggiunta");
                }
            });
        }
        
        function deleteItem(id, taglia){
            fetch('carrello?id=' + id + '&taglia=' + taglia + '&action=delete', {
                method: 'DELETE'
            })
            .then(response => {
                if(response.ok){
                    location.reload();
                }else{
                    alert("Errore nella rimozione");
                }
            });
        }
        </script>
    </head>
    <body onload="history.pushState({ foo: 'bar' }, '', 'carrello.jsp')">
        
        <nav class="nav-carrello">
            <ul>
                <li></li>
            </ul>
            <img class="nav-logo" src="assets/logo/logo.png">
            <div></div>
        </nav>
        <br><br>
        <button class="btn_catalogo" onclick="alert('Vuoi andare al catalogo?'); location.href='index.jsp'"> Vai al catalogo </button>
        <br><br>
        
        <%
            URL url = new URL("http://localhost:8080/4SKI/carrello");
            String add = request.getParameter("add");
            String remove = request.getParameter("remove");
            String update = request.getParameter("update");
            String qta = request.getParameter("qta");
            if(add != null ){
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                PrintWriter writer = new PrintWriter(
                        new OutputStreamWriter(conn.getOutputStream()));
                writer.println(add);
                writer.flush();
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream()));
                conn.disconnect();
            }
            if(remove != null){
                URL url_remove = new URL("http://localhost:8080/4SKI/carrello?id="+remove);
                HttpURLConnection conn = (HttpURLConnection) url_remove.openConnection();
                conn.setRequestMethod("DELETE");
                conn.getInputStream();
                conn.disconnect();
            }
            if(update != null && qta != null){
                URL url_update = new URL("http://localhost:8080/4SKI/carrello?id="+update+"&qta="+qta);
                HttpURLConnection conn = (HttpURLConnection) url_update.openConnection();
                conn.setRequestMethod("PUT");
                conn.getInputStream();
                conn.disconnect();
            }
        
            String nome = (String) request.getAttribute("nome");
            if (nome == null) {
                nome = "Utente";
            }
                
        %>
        
        <h2 class="utente" >Ciao <%= nome %></h2>
        <br><br>
        <form>
            <table>
                
    <%
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream()));
            String jsonCarrello = reader.readLine();
            Jsonb jb = JsonbBuilder.create();
            Lista carrello = jb.fromJson(jsonCarrello, Lista.class);
            ArrayList<Articolo> articoli = carrello.getArticoli();
            for(int i = 0; i<articoli.size(); i++){
                Articolo articolo = articoli.get(i);
                out.println("<tr>");
                
                out.println("<td style='font-weight: bold'>"+articolo.getNome()+"</td>");
                out.println("<td>"+articolo.getDescrizione()+"</td>");
                
                out.println("<td>"+articolo.getTaglia()+"</td>");
                
                out.println("<td style='text-align:right'>"+articolo.getPrezzo()+" &euro;</td>");
                out.println("<td><input readonly type='number' min=1 value="+articolo.getQuantita()+" oninput='update("+articolo.getId()+", event)'></td>");
                
                out.println("<td><button type='button' onclick='addItem("+articolo.getId()+", \""+articolo.getTaglia()+"\")'>+</button></td>");
                out.println("<td><button type='button' onclick='removeItem("+articolo.getId()+", \""+articolo.getTaglia()+"\")'>-</button></td>");
                out.println("<td><button type='button' onclick='deleteItem("+articolo.getId()+", \""+articolo.getTaglia()+"\")'>Rimuovi</button></td>");
            }
    %>   
    
                <tr>
                    <td></td>
                    <td></td>
                    <td style="font-style: italic">Totale</td>
                    <td class="prezzo"><%=carrello.getImporto()+" &euro;"%></td>
                </tr>
            </table>
        </form>
    </body>
</html>
