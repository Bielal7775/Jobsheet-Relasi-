class Mahasiswa { 

    public String namaMhs; 

    public Matakuliah[] mk; 

     

    public Mahasiswa(){ 

    } 

     

    public Mahasiswa(String nm, Matakuliah[] kul){ 

        namaMhs = nm; 

        mk = kul; 

    } 

     

    public void tampilData(){ 

        System.out.print("Nama Mhs = "+namaMhs); 

        for(int i=0; i<mk.length; i++){ 

            mk[i].tampilData(); 

        } 

    } 

} 