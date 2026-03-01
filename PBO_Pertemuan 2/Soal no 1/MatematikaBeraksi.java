/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO LOQ
 */

class MatematikaSeru{
    int tambahan(int a, int b){
        return a + b;
    }
    
    int kurang(int a, int b){
        return a -  b;
    }
    
    int kali(int a, int b){
        return a *  b;
    }
    
    int bagi(int a, int b){
        return a /  b;
    }
}

public class MatematikaBeraksi {
    public static void main(String[] args){
        MatematikaSeru hasil = new MatematikaSeru();
        
        System.out.println("Penjumalahan : " + "20 + 10 = " + hasil.tambahan(20, 10));
        System.out.println("Pengurangan  : " + "10 - 5  = " + hasil.kurang(10, 5));
        System.out.println("Perkallian   : " + "10 x 3  = " + hasil.kali(10, 3));
        System.out.println("Pembagian    : " + "20 / 2  = " + hasil.bagi(20, 2));
    }
}
