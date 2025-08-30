/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package frame04;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;

/**
 *
 * @author unisanta
 */
public class LivroDAL {

    private static ObjectContainer db;
        
    public static void conecta(String _bd)
    {
        db = Db4o.openFile("meubanco.dbo");
    }

    public static void desconecta()
    {
        db.close();
    }

    public static void inseriLivro(Livro umlivro)
    {
        
        db.set(umlivro);
    }

    public static void consultaLivro(Livro umlivro)
    {
        ObjectSet<Livro> lista;
        Livro aux;
        lista = db.get(umlivro); 
        while (lista.hasNext()){
            aux = lista.next();
            umlivro.setAutor(aux.getAutor());
            umlivro.setEditora(aux.getEditora());
            umlivro.setAnoEdicao(aux.getAnoEdicao());
            umlivro.setLocalizacao(aux.getLocalizacao());
        }
    }
    
     public static void deletaLivro (Livro umlivro)
    {
     ObjectSet<Livro> lista;
    
  Erro.setErro(false);
 
    lista = db.get(umlivro);
    if (lista.hasNext())
    {
        umlivro = lista.next();
        db.delete(umlivro);
    }
    else
    {
        Erro.setErro("Livro nao localizado."); return;
    }
 
    }
     public static void alteraLivro (Livro umlivro)
     {
       ObjectSet<Livro> lista;
  
  Livro consulta = new Livro();
  consulta.setTitulo(umlivro.getTitulo());
  
  Erro.setErro(false);
   lista = db.get(consulta);
    if (lista.hasNext())
    {
        consulta = lista.next();
        consulta.setAutor(umlivro.getAutor());
        consulta.setEditora(umlivro.getEditora());
        consulta.setAnoEdicao(umlivro.getAnoEdicao());
        consulta.setLocalizacao(umlivro.getLocalizacao());
        db.set(consulta);
    }
    else
    {
        Erro.setErro("Livro nao localizado."); return;
    }
  }
 }

