import java.util.Scanner;
public class Uas {


    Scanner ns = new Scanner(System.in);
    String[] namaPenyewa = new String[4];
    String[] jenisKendaraan = new String[4];
    int[] jumlahHariSewa = new int[4];
    double[] hargaSewa = new double[4];
    double[] totalHargaSewa = new double[4];
    double totalSewa = 0;
    double harga = 0;
    double motor = 0;
    double mobil = 0;
    double miniBus = 0;
    double diskon = 0;
    int pilihan;
    boolean dataDisimpan = false;


    public void MenuUtata(){
        System.out.println("================Menu Utama==============");
        System.out.println("1.  Masukkan nama penyewa ");
        System.out.println("2.  Menampilkan data penyewa ");
        System.out.println("3.  Menampilkan ringkasan rental");
        System.out.println("4.  keluar dari program");
        System.out.println("silahkan memilih menu");
    }
    public void inputData(){
        
        for(int i = 0; i < 4; i++){
            System.out.println("Masukkan nama penyewa ke- "+ (i+1)+ " : ");
            namaPenyewa[i] = ns.nextLine();

            System.out.println("Masukkan jenis kendaraan ke- "+ (i+1)+ " : ");
            jenisKendaraan[i] = ns.nextLine();

            System.out.println("masukkan jumlah hari sewa ke-"+ (i+1)+" :");
            jumlahHariSewa[i] = ns.nextInt();
            
            ns.nextLine();
        }
        dataDisimpan = true;
        System.out.println("Data anda telah tersimpan");
    }
    public void hargaKendaraan(){
        if(!dataDisimpan){
            System.out.println("pilihan anda tidak valid");
            return;
        }
        miniBus = 0;
        mobil = 0;
        motor = 0;
        totalSewa = 0;
        for(int i = 0; i < 4; i++){
         totalHargaSewa   [i] = hargaSewa[i] + jumlahHariSewa[i];
          totalSewa += totalHargaSewa[i];  
          
        }    
        
        
            if(motor <= 300000 && motor >= 150000){
            diskon = totalSewa*0.15;
            System.out.println("anda mendapatkan diskon 15%"+ "anda mendapat harga ekonomis");
        }
        else if (mobil <= 750000){
            diskon = totalSewa*0.15;
            System.out.println("anda mendapatkan diskon 15%"+ "anda mendapatkan harga standard");

        }
        else if(miniBus >= 750000){
            diskon = totalSewa*0.15;
            System.out.println("anda mendapatkan diskon 15%" + "anda mendapatkan harga premium");

        }
        else{
            System.out.println("anda tidak mendapatkan dsikon");
        }
        totalSewa = motor-diskon;
        totalSewa = mobil-diskon;
        totalSewa = miniBus-diskon;
            System.out.println("Total sewa : Rp " + motor);
            System.out.println("Diskon        : Rp " + diskon);
            System.out.println("Total sewa   : Rp " + mobil);
            System.out.println("Total sewa  :Rp"+ miniBus );
            System.out.println("diskon" + "total diskon");
            System.out.println("jumlah motor" + "total motor");
            System.out.println("jumlah mobil "+ "total mobil");
            System.out.println("jumlah minibus"+ "total minibus");
        

        
        
    }

    public void hargaSewa(){
        pilihan = ns.nextInt();
        switch (pilihan) {
            case 1:
                motor =75000;
                break;
            case 2: 
                mobil =250000;
                break;
            case 3: 
                miniBus = 400000;
                break;
            case 4:
                System.out.println("keluar program");
                
        
            default:
                System.out.println("input anda tidak valid");
                break;
        }
    }

    public void kategoriPenyewaan(){
        if(motor == 75000){
            System.out.println("Anda sedang menyewa sebuah motor");
        
        }
        else if(mobil == 250000){
            System.out.println("anda sedang menyewa mobil");
        }
        else if (miniBus == 400000){
            System.out.println("anda sedang menyewa mini bus");
        }

    }

    







    public static void main(String[] args) {
        Uas Obj = new Uas();
        
        int pilihan;
        char ulang;
         do{
            Obj.MenuUtata();
            pilihan = Obj.ns.nextInt();
            Obj.ns.nextLine();
            switch (pilihan) {
                case 1:
                    Obj.inputData();
                    break;
                case 2:
                    Obj.hargaSewa();
                    Obj.kategoriPenyewaan();
                    break;
                case 3:
                    Obj.kategoriPenyewaan();
                    Obj.hargaKendaraan();
                    break;
                case 4:
                    System.out.println("program selesai");
                    return;
                default:
                    System.out.println("Pilihan tidak valid");
                    
            }   System.out.println("Apakah anda ingin kembali ke menu utama? (y/n) : ");
                ulang = Obj.ns.nextLine().charAt(0);



         }while (ulang == 'y' || ulang == 'Y');
         System.out.println("program selesai");{
            
         }
        
        













        
        

        
    }
}
