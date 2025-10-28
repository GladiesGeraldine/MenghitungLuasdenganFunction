import java.util.Scanner;
public class menghitungLuas {
    public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
        do {
        
        System.out.println("Apa luas yang ingin anda hitung?");
        System.out.println("1. Luas Persegi");
        System.out.println("2. Luas Persegi");
        System.out.println("3. Luas Segitiga");
        System.out.println("4. Luas Lingkaran");
        System.out.print("Masukkan pilihan: ");
        int pilihan=input.nextInt();
        System.out.println();

        switch (pilihan) {
            case 1:
                System.out.print("Masukkan nilai sisi: ");
                int s=input.nextInt();
                System.out.println("Luas Persegi adalah " +menghitungLuasPersegi(s));
                break;
            case 2:
                System.out.print("Masukkan nilai panjang: ");
                int p=input.nextInt();
                System.out.print("Masukkan nilai lebar: ");
                int l=input.nextInt();
                System.out.println("Luas persegi panjang adalah " +menghitungLuasPersegi(p, l));
                break;
            case 3:
                System.out.print("Masukkan nilai alas: ");
                int a=input.nextInt();
                System.out.print("Masukkan nilai tinggi: ");
                int t=input.nextInt();
                System.out.println("Luas segitiga adalah " +menghitungLuasSegitiga(a, t));
                break;
            case 4:
                System.out.print("Masukkan nilai jari-jari: ");
                int r=input.nextInt();
                System.out.println("Luas lingkaran adalah " +menghitungLingkaran(r));
            default:
                System.out.println("Pilihan tidak valid");
                break;
            }    
            System.out.println();
            System.out.print("Apakah anda ingin menghitung luas lagi? ya/tidak");
            String ingin=input.nextLine();}
         while (!ingin.equalsIgnoreCase("tidak"));
         System.out.println();
    input.close();    
}
    public static int menghitungLuasPersegi(int s){
        int luasPersegi=s*s;
        return luasPersegi;
    }
    public static int menghitungLuasPersegi(int p, int l){
        int luasPersegi=p*l;
        return luasPersegi;
    }
    public static double menghitungLuasSegitiga(int a, int t){
        double luasSegitiga=0.5*a*t;
        return luasSegitiga;
    }
    public static double menghitungLingkaran(int r){
        double luasLingkaran=3.14*r*r;
        return luasLingkaran;
    }

}
