/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO LOQ
 */
public class MatematikaBeraksiV2 {
    public static void main(String[] args){
        Matematika hitung = new Matematika();
        
        System.out.println("Penjumalahan : " + "20 + 10 = " + hitung.tambah(20, 10));
        System.out.println("Pengurangan  : " + "10 - 5  = " + hitung.kurang(10, 5));
        System.out.println("Perkallian   : " + "10 x 3  = " + hitung.kali(10, 3));
        System.out.println("Pembaguan    : " + "20 / 2  = " + hitung.bagi(20, 2));
    }
}
