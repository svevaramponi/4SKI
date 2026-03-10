/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

async function calcoloArticoli(){

    const risposta = await fetch('carrello.txt', { cache: 'no-store' });
    const testo = await risposta.text();
    const carrelli = JSON.parse(testo);
    const subtotale = carrelli.importo;

    document.getElementById('btn1').addEventListener('mouseenter', () => {
    document.getElementById('btn1').title = 'Subtotale: ' + subtotale + ' €';
});
}
window.onload = calcoloArticoli;



function alertTaglia(tagliaId) {
    const taglia = document.getElementById(tagliaId).value;
    if (taglia === "-") {
        alert("Seleziona taglia!");
        return false;
    }
    return true;
}


function mostraEventi(){
    document.getElementById('prodotti').style.display = 'none';
    document.getElementById('eventi').style.display = 'block';
}

function mostraProdotti(){
    document.getElementById('prodotti').style.display = '';
    document.getElementById('eventi').style.display = 'none';
}
