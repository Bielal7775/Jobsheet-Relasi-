class Main{ 

    public static void main (String[] args){ 

      Processor p = new Processor("Ryzen 5", 4, 4.3); 

      Laptop l = new Laptop("Acer", p); 
        l.tampilData(); 

       

      Laptop l1 = new Laptop("Asus", new Processor ("Intel 9", 3, 3.8)); 
        l1.tampilData(); 
    } 
} 