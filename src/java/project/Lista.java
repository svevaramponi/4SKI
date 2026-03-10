/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
import java.util.ArrayList;
/**
 *
 * @author sveva
 */



public class Lista {
    private String nome;
    private ArrayList<Articolo> articoli;
    private float importo;

    public Lista() {
    }

    public Lista(String nome, ArrayList<Articolo> articoli, float importo) {
        this.nome = nome;
        this.articoli = articoli;
        this.importo = importo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Articolo> getArticoli() {
        return articoli;
    }

    public void setArticoli(ArrayList<Articolo> articoli) {
        this.articoli = articoli;
    }

    public float getImporto() {
        return importo;
    }

    public void setImporto(float importo) {
        this.importo = importo;
    }
    
    public void updateTotal(){
        float total = 0.0f;
        for(int i=0; i<articoli.size(); i++){
            Articolo a = articoli.get(i);
            total += (a.getQuantita()*a.getPrezzo());
        }
        this.setImporto(total);
    }
    
}

