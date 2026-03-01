/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO LOQ
 */

class Bingo{
    public void mainkan(){
        cetak("B-I-N-G-O");        
        cetak("(clap)-I-N-G-O");
        cetak("(clap)-(clap)-N-G-O");
        cetak("(clap)-(clap)-(clap)-G-O");
        cetak("(clap)-(clap)-(clap)-(clap)-O");
        cetak("(clap)-(clap)-(clap)-(clap)-(clap)");
    }
    
    public void cetak(String teks){
        System.out.println("There was a farmer who had a dog,");
        System.out.println("And Bingo was his name-o");
        for (int i = 0; i < 3; i++) {
            System.out.println(teks);
        }
        System.out.println("And Bingo was his name-o\n");
    }
}

public class BingoBeraksi {
   public static void main(String[] args){
      Bingo lagu = new Bingo();
      lagu.mainkan();
   } 
}