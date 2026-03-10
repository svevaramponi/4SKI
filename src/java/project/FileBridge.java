/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.json.JSONObject;

/**
 *
 * @author sveva
 */
public class FileBridge {
    
    List<JSONObject> list;
    String path;
    public FileBridge(String collectionName){
       // this.path = "C:\\Users\\Studente\\gruppo_4\\4SKI\\web\\"+collectionName+".txt";
        this.path= "C:\\Users\\sveva\\Documents\\NetBeansProjects\\4SKI\\web\\"+collectionName+".txt";
        this.list = new ArrayList<>(); 
        try(Stream<String> lines = Files.lines(Paths.get(this.path))){
            lines.forEach(line-> {
                JSONObject doc = new JSONObject(line);
                list.add(doc);
            });
        }
        catch(IOException e ){
            e.printStackTrace();
        }
    }
    
    public ArrayList<String> list(){
        ArrayList<String> al = new ArrayList<>();
        this.list.forEach(doc -> al.add(doc.toString()));
        return al;
    }
    
    public String get(String key, String value){
        JSONObject doc=null;
        for(JSONObject line: list){
            if(line.getString(key).equals(value)){
               doc = line;
            }
        }
        if(doc != null){
            return doc.toString();
        } 
        else{
            return null;
        }
    }
    public String get(String key, int value){
        JSONObject doc=null;
        for(JSONObject line: list){
            if(line.getInt(key)==value){
               doc = line;
            }
        }
        if(doc != null){
            return doc.toString();
        } 
        else{
            return null;
        }
    }
    
    public void add(String json){
        JSONObject doc = new JSONObject(json);
        this.list.add(doc);
        this.save();
    }
    public void update(String key, String value, String json){
        int index = -1;
        for(int i = 0; i<this.list.size(); i++){
             if(this.list.get(i).getString(key).equals(value)){
              index = i;
            
            }
        }
        if(index >=0 ){
            this.list.set(index, new JSONObject(json) );
        } 
        this.save();
    }
    private void save(){
        
        try{
            Path filePath = Paths.get(this.path);
            Files.deleteIfExists(filePath);
            Files.createFile(filePath);
            for (JSONObject line: list) {
                Files.writeString(filePath, line.toString() + System.lineSeparator(),
                    StandardOpenOption.APPEND);
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }

}