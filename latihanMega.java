//aturcara ini adalah latihan mega mengira gaji pekerja//
import java.util.Scanner;
public class latihanMega{
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);

		String namaPekerja;
		int bilhari;
		int jumlahgaji;

		System.out.println("Nama Pekerja: ");
		namaPekerja = input.nextLine();

		System.out.println("Masukkan hari bekerja sebulan (1-31): ");
		bilhari = input.nextInt();

		// Ulang selagi bilangan hari berkerja lebih 31
		while (bilhari >31) {
			System.out.println("Ralat! Bilangan hari tidak boleh melebihi 31 hari.");
			System.out.println("Sila masukkan semula bilangan hari bekerja: ");
			bilhari = input.nextInt();
			System.out.println("System memaparkan rumusan gaji bulanan bagi pengguna");
		}

		jumlahgaji = bilhari * 180;
        
	
		
		System.out.println("===================================");
		System.out.println("\n SLIP GAJI MEGA INDUSTRIES SDN BHD \n");
		System.out.println("===================================");
		System.out.println("Nama Pekerja: " + namaPekerja);
		System.out.println("Bilangan hari bekerja: " + bilhari);
		System.out.println("Kadar Gaji Sehari: RM180.00");
		System.out.println("Gaji Bulanan:" + jumlahgaji);
		System.out.println("===================================");
		
	}
}
 