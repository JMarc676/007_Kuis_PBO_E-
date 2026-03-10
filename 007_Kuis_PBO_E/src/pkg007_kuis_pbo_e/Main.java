/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg007_kuis_pbo_e;
import Pengiriman.*;
import exception.DataPengirimanInvalidException;
import java.util.InputMismatchException;
import java.util.Scanner;


/**
 *
 * @author Lab Informatika
 */
public class Main {

	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Pengiriman[] antrean = new Pengiriman[100];
		int JumlahSukses = 0;
		boolean isRunning = true;
		System.out.println("-= OOP EXPRESS LOWBUDGET BJIR =-");
		
		while (isRunning && JumlahSukses < 100){
			System.out.println("\n--- Input Pengiriman Ke ---" + (JumlahSukses + 1) + "---");
			
			try {
				System.out.println("Nomor Resi! awali 'EXP') : ");
				String Resi = input.nextLine();
				
				System.out.println("kode pos) : ");
				String Kodepos = input.nextLine();
				
				System.out.println("Jalan (Alamat");
				String Jalan = input.nextLine();
				
				System.out.println("Kota Tujuan");
				String Kota = input.nextLine();
				
				System.out.println("Level Layanan Pengiriman (1=Reguler 2=Prioritas 3=Instan): ");
				int Level = input.nextInt();
				input.nextLine();
				
				Alamat alamat =  new Alamat(Kodepos, Jalan, Kota);
				if (Level == 1){
					antrean[JumlahSukses] =  new PengirimanReguler(Kodepos, Jalan, Kota);
				} else if (Level == 2){
					antrean[JumlahSukses] =  new PengirimanInstan(Kodepos, Jalan, Kota);
					} else if (Level == 3){
					antrean[JumlahSukses] =  new PengirimanInstan(Kodepos, Jalan, Kota);
				} else {
						throw new DataPengirimanInvalidException("FATALERROR! COBA ULANG LAGI");
					}
				JumlahSukses++;
				System.out.println("TRANSAKSI BERHASIL & RESI AKAN SEGERA DITERBITKAN");
			} catch (DataPengirimanInvalidException e){
				System.out.println("INVALID!!! Fatal error 404!!" + e.getMessage());
			
			} catch (InputMismatchException e){
				System.out.println("ERROR COBA LAGI!!! ");
				input.nextLine();
			} catch (Exception e){
				System.out.println("[FATAL] ERROR ERROR ERROR");
				input.nextLine();
			}
			
			System.out.println("\n Cetak Resi baru lagi? y/n ");
			if (input.nextLine().equalsIgnoreCase("n")) {
				isRunning = false;
			}
		}
		System.out.println("REKAPITULASI INFORMASI RESI");
		if (JumlahSukses == 0){
			System.out.println("Belum ada Nomor Resi untuk di cek");
		} else {
			for(int i = 0; i< JumlahSukses; i++){
				Pengiriman p = antrean[i];
				System.out.println("Kode Resi : " + p.getResi());
				System.out.println("AlAMAT : " + p.getalamat().getinfoalamat());
				
			
			System.out.println("Total Biaya : Rp " + hitungTotalBiaya());
			if (p instanceof LayananEksklusif){
				LayananEksklusif fitur = (LayananEksklusif) p;
				System.out.println("Fitur : " + fitur.getfitur());
				
			}

		}
		// TODO code application logic here
	}
	System.out.println("Sesi Cek resi diakhiri.");
	input.close();
	
}

	private static String hitungTotalBiaya() {
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}
}
