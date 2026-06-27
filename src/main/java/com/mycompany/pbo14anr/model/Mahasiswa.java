package com.mycompany.pbo14anr.model;

public class Mahasiswa {
    //atribut
    private int id;
    private String npm;
    private String nama;
    private double ipk;

    //constructor 1
    public Mahasiswa() {
        
    }

    //constructor 2
    public Mahasiswa(int id, String npm, String nama, double ipk) {
        this.id = id;
        this.npm = npm;
        this.nama = nama;
        this.ipk = ipk;
    }
    
    
    
    
    //method
    public void mendaftarUlang(){
        System.out.println("Mahasiswa mendaftar ulang");
    }

    //getter
    public int getId() {
        return id;
    }

    public String getNpm() {
        return npm;
    }

    public String getNama() {
        return nama;
    }

    public double getIpk() {
        return ipk;
    }

    public void setId(int id) {
        this.id = id;
    }

    //setter
    public void setNpm(String npm) {
        this.npm = npm;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    public void viewData() {
        System.out.println("ID: " + this.id);
        System.out.println("NPM: " + this.npm);
        System.out.println("NAMA: " + this.nama);
        System.out.println("IPK: " + this.ipk);
    }
}
