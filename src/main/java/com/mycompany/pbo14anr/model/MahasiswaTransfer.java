package com.mycompany.pbo14anr.model;

public class MahasiswaTransfer extends Mahasiswa {
    private double ipkSebelumnya;

    public double getIpkSebelumnya() {
        return ipkSebelumnya;
    }

    public void setIpkSebelumnya(double ipkSebelumnya) {
        this.ipkSebelumnya = ipkSebelumnya;
    }

    //constructor
    public MahasiswaTransfer() {
    }
    
    public MahasiswaTransfer(double ipkSebelumnya) {
        this.ipkSebelumnya = ipkSebelumnya;
    }

    public MahasiswaTransfer(double ipkSebelumnya, int id, String npm, String nama, double ipk) {
        super(id, npm, nama, ipk);
        this.ipkSebelumnya = ipkSebelumnya;
    }
    
    
}
