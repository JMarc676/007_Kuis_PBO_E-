/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pengiriman;

/**
 *
 * @author Lab Informatika
 */
public class Alamat {
	private final String KodePos;
	private final String Jalan;
	private final String Kota;
	
	public Alamat(String KodePos, String Jalan , String Kota){
		this.KodePos = KodePos;
		this.Jalan = Jalan;
		this.Kota = Kota;
		
	}
	
	public String getInfoAlamat(){
	return KodePos + " " + Jalan + "= Kota Tujuan : " + Kota;
	}
	
	
}
