package com.mycompany.pbo14anr;

import com.mycompany.pbo14anr.model.Mahasiswa;

public class App {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        String nama = "mirza";
        
        //NamaClass namaObjek = new Constructor();
        Mahasiswa mahasiswa = new Mahasiswa();
        mahasiswa.mendaftarUlang();
        
        //setter
        mahasiswa.setId(1);
        mahasiswa.setNpm("0001");
        mahasiswa.setNama("Wahid");
        mahasiswa.setIpk(3.89);
        
        //NamaClass namaObjek = new Constructor();
        Mahasiswa objekMahasiswa = new Mahasiswa();
        
        objekMahasiswa.setId(2);
        objekMahasiswa.setNpm("0002");
        objekMahasiswa.setNama("Dwi");
        objekMahasiswa.setIpk(3.22);
        
        System.out.println(mahasiswa.getNama());
        System.out.println(objekMahasiswa.getNama());
        
        //method
        objekMahasiswa.viewData();
        
        //constructor baru
        Mahasiswa saya = new Mahasiswa(3, "0003", "Trio", 3.33);
        
        saya.viewData();
        
    }
}
