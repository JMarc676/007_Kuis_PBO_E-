/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pengiriman;
import exception.DataPengirimanInvalidException;


/**
 *
 * @author Lab Informatika
 */
public abstract class Pengiriman {

	protected String Resi;
	protected Alamat alamat;
	protected double BiayaDasar;
	public Pengiriman(String kodePos, Alamat alamat,double BiayaDasar) throws DataPengirimanInvalidException {
		if (BiayaDasar <= 0){
		throw new DataPengirimanInvalidException("Harag tdk blh nol atau negatif.");
		
		}
		this.Resi = Resi;
		this.alamat = alamat;
		this.BiayaDasar = BiayaDasar;
	} 
	public abstract double hitungTotalBiaya();

	public String getResi() {
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}

	public Object getalamat() {
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}
	}
	