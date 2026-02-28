// class mo ta cho 1 danh sach brand
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import tool.ConsoleInputter;

/**
 *
 * @author Hundreds
 */
// class chua danh sach doi tuong Brand va xu li, quan li doi tuong 

public class BrandList extends ArrayList<Brand>{ 
    
    //ctor trong
    public BrandList(){
        
    }
    // ham de in phan dau cua table
    public void printColHeader(){
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("| brandID    | brandName                                  | soundBrand     | price   |");
        System.out.println("--------------------------------------------------------------------------------------");
    }
    // ham in ra ket thuc cua table
    public void printEndTable(){
        System.out.println("--------------------------------------------------------------------------------------");
    }
   /*
    Function doc tu file
    check xem file co existed khong
    try catch tranh IOE
    use FileReader va BufferReader de doc tung dong
    while doc tung line != null
    chia line thanh 3 phan bang split ","
    phai kiem tra xem ID co duplicated khong va ID isEmpty khong
    luu part vo String rieng part 3 dung split ":" de tach ra thanh 2 phan tu khac
    Goi doi tuong cho 4 parameter roi save vo arraylist
    close BufferReader va FileReader
    */  
    public void readFile(String fname){
        File f = new File(fname);
        if(!f.exists()){
            System.out.println("File doesn't exist");
            return;
        }
        try {
            FileReader fr = new FileReader(f);
            BufferedReader bf = new BufferedReader(fr);
            String line;
            while((line = bf.readLine()) != null){
                String parts[] = line.split(",");
                int pos = indexOf(new Brand(parts[0].trim()));
                if(pos<0 && !(parts[0].trim().isEmpty())){
                    String brandID = parts[0].trim().toUpperCase();
                    String brandName = parts[1].trim();
                    
                    String segment[] = parts[2].trim().split(":");
                    String soundBrand = segment[0].trim();
                    double price = Double.parseDouble(segment[1].replace("B", ""));
                    Brand b = new Brand(brandID, brandName, soundBrand, price);
                    this.add(b);
                }
            }
            bf.close();
            fr.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    /* Ham in ra tat ca danh sach
    check xem list co empty khong
    duyet tuan tu in ra theo fommatted
    */
    public void printAll(){
        if(this.isEmpty()){
            System.out.println("Brand list is empty");
            return;
        }
        
        printColHeader();
        for(int i = 0; i < this.size(); i++){
            System.out.println(this.get(i).formatted());
        }
        printEndTable();
    }
    /* ham them 1 brand moi
    Check xem ID co duplicated khong
    dung indexOf de lay ra vi tri, de di check
    brandName nhap theo regex
    soundBrand khong duoc empty
    price nhap tu 0 den 120 vi, xe co gia tri lon nhat cua BNW là 120 billions
    gan cac parameter vao doi tuong 
    add doi tuong vao list
    */
    public void addNewBrand(){
        String brandID;
        String brandName;
        String soundBrand;
        Double price;
        int pos;
        do{
            brandID = ConsoleInputter.getStr("Enter brand ID").trim();
            pos=indexOf(new Brand(brandID));
            if(pos>=0) System.out.println("Brand ID is duplicated!");
        }while(pos>=0);
        
        do {            
            brandName = ConsoleInputter.getStr("Enter brand name").trim();
            if (brandName.isEmpty()) System.out.println("Brand name cannot be empty");
        } while(brandName.isEmpty());
        

        do {
            soundBrand = ConsoleInputter.getStr("Enter Sound manufacturer").trim();
            if (soundBrand.isEmpty()) System.out.println("Sound manufacturers cannot be empty");
        }while(soundBrand.isEmpty());
        
        price = ConsoleInputter.getDouble("Enter price", 0, 120);
        
        Brand b = new Brand(brandID, brandName, soundBrand, price);
        this.add(b);
        System.out.println("Success");
    }
    /* ham in ra theo ID brand
    check xem list co empty khong
    cho user nhap brand id khong can regex
    dung indexOf de co duoc vi tri cua brand nho brandID
    neu pos<0 nghia la  khong co ID do, in ra thong bao khong ton tai
    nguoc lai, thi ra thong tin cua brand do
    */
    public void printByID(){
        if(this.isEmpty()){
            System.out.println("Brand list is empty");
            return;
        }
        
        String brandID = ConsoleInputter.getStr("Enter brand ID to research").trim();
        int pos = indexOf(new Brand(brandID));
        
        if(pos<0){
            System.out.println("This brand does not exist!");
        }else{
            printColHeader();
            System.out.println(this.get(pos).formatted());
            printEndTable();
        }
    }
    /* ham cap nhat thong tin bang ID brand
    check xem list co empty khong
    cho user nhap ID
    dung indexOf de lay vi tri bang ID
    neu indexOf <0 thi in ra khong existed
    nguoc lai, cho nguoi dung nhap thong tin cap nhat
    cho user nhap, neu empty thi khong update, co thi check xem co dung voi regex cua brandName va cap nhat. Con lai thi inra thong bao
    soundBrand tuong tu nhung khong check regex
    price thi keu user nhap 0 neu khong muon update, dung if de check xem user co muon thay doi price khong
    In ra thong bao succeess
    */
    public void updateByID(){
        if(this.isEmpty()){
            System.out.println("Brand list is empty");
            return;
        }
        
        String brandID = ConsoleInputter.getStr("Enter brand ID to research").trim();
        int pos = indexOf(new Brand(brandID));
        
        if (pos < 0) {
            System.out.println("This brand does not exist!");
        } else {
            String brandName;
            String soundBrand;
            Double price;
            
            brandName = ConsoleInputter.getStr("Enter brand name");
            if(!brandName.isEmpty()) this.get(pos).setBrandName(brandName);
            
            soundBrand = ConsoleInputter.getStr("Enter sound brand");
            if(!soundBrand.isEmpty()) this.get(pos).setSoundBrand(soundBrand);
            
            price = ConsoleInputter.getDouble("Enter price (0 for no update)", 0, 120);
            if (price!=0) this.get(pos).setPrice(price);
            System.out.println("Success");
        }
    }
    /* Ham in ra cac brand co price <= price user nhap
    check xem list co empty khong
    cho user nhap price
    duyet tung phan tu va loc ra cac brand co price <= sau do in ra
    */
    public void printByPriceLess(){
        if(this.isEmpty()){
            System.out.println("Brand List is empty");
            return;
        }
        
        double price = ConsoleInputter.getDouble("Enter price", 0.0, 120.0);
        
        printColHeader();
        for(int i = 0 ; i< this.size(); i++){
            if(this.get(i).getPrice()<price){
                System.out.println(this.get(i).formatted());
            }
        }
        printEndTable();
    }
    /* ham luu file
    check xem list co empty khong
    try cacth de tranh IOE
    dung PrintWirter(ten file)
    cho chay tung phan tu bang for
    in cac phan tu thanh tung line bang println
    close PrintWriter
    In ra thong bao success
    */
    public void saveFile(String fName){
        if(this.isEmpty()){
            System.out.println("Brand list is empty");
            return;
        }
        
        try{
            PrintWriter pw = new PrintWriter(fName);
            for (int i=0; i<this.size(); i++)
                pw.println(this.get(i));
            pw.close();
            System.out.println("Data have been saved.");
        }
        catch(Exception e){
            System.out.println(e);
        }   
    }
}//class BrandList
