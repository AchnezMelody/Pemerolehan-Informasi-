package SourcePackage;

// Membuat kontrak/daftar aturan bernama Increment yang wajib diikuti oleh class yang memakainya
public interface Increment {
    
    // Aturan wajib: setiap class yang memakai kontrak ini harus membuat fungsi bernama inc()
    public void inc();
    
}