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
public class PengirimanInstan {


	public class PengirimanInstan extends Pengiriman implements LayananEksklusif {
	public PengirimanInstan (String Resi, Alamat alamat, double BiayaDasar) throws DataPengirimanInvalidException{
		super(Resi,alamat, BiayaDasar);
	}


	@Override
	public String getfitur() {
		return "DIKIRM DI HARI YG SAMA!!!";
		
	
}

	@Override
	public double hitungTotalBiaya(){
	return BiayaDasar + 150000;
}
	}