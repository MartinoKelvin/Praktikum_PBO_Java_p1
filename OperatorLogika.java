public class OperatorLogika { 
    public static void main(String[] args) { 
        int nilai = 55; 
        boolean hadir = true; 
        if(nilai >= 75 && hadir){ 
        System.out.println("Mahasiswa lulus praktikum PBO");
        }
        if(nilai < 75 || !hadir){
        System.out.println("Mahasiswa tidak lulus praktikum PBO");
        }
    } 
} 
