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
public class PengirimanReguler extends Pengiriman {
	public  PengirimanReguler (String Resi, Alamat alamat, double BiayaDasar) throws DataPengirimanInvalidException{
		super(Resi,alamat, BiayaDasar);
	}


	@Override
	public double hitungTotalBiaya() {
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}
}
	

