// class mo ta cho 1 danh sach car
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.BufferedReader;// đọc 1 dòng
import java.io.File;
import java.io.FileReader;// đọc 1 ký tự
import java.io.PrintWriter;// ghi 1 dòng
import java.util.ArrayList;// nhóm tổng quát
import java.util.TreeSet;
import tool.ConsoleInputter;// công cụ nhập liệu

/**
 *
 * @author Hundreds
 */
// class chua danh sach doi tuong Car va xu li, quan li doi tuong

public class CarList extends ArrayList<Car> { 

    public static final String FRAMEID_PAT = "^F\\d{5}$"; // theo de bai phai format co 'F' o dau va 5 chu so phia sau
    public static final String ENGINEID_PAT = "^E\\d{5}$";// theo de bai phai format co 'E' o dau va 5 chu so phia sau
     // Danh sách các brand phải có trước nên nó là data của lớp này
    BrandList bList;
    //Ctor gan brand list
    public CarList(BrandList bList) {
        this.bList = bList;
    }
    // ham de in phan dau cua table
    public void printColHeader() {
        System.out.println("-------------------------------------------------------------");
        System.out.printf("| %-6s | %-10s | %-10s | %-10s | %-10s |\n", "CarID", "BrandID", "Color", "FrameID", "EngineID");
        System.out.println("-------------------------------------------------------------");
    }
    // ham in ra ket thuc cua table
    public void printEndTable() {
        System.out.println("-------------------------------------------------------------");
    }
    /*Ham doc file cua Car
    check xem file co exist khong
    try catch de tranh IOE
    dung FileReader vaf BufferReader de doc tung dong trong file
    dung vong lap while chay den khi nao BF bang NULL
    dung String line de chua noi dung tung dong
    cat line thanh tung phan bawng spilit ","
    luu tung thanh phan carID, brandID, color, frameID, engineID
    luu cac gtri vao doi tuong Car roi add vao list
    close BufferReader va FileReader
    */
    public void readFile(String fname) {
        File f = new File(fname);
        if(!f.exists()){
            System.out.println("Car list is empty");
            return;
        }
        try {
            FileReader fr = new FileReader(f);
            BufferedReader bf = new BufferedReader(fr);
            String line;
            while((line = bf.readLine()) != null){
                String parts[] = line.split(",");
                String carID = parts[0].trim();
                String brandID = parts[1].trim();
                String color = parts[2].trim();
                String frameID = parts[3].trim();
                String engineID = parts[4].trim();
                Car c = new Car(carID, brandID, color, frameID, engineID);
                this.add(c);
            }
            bf.close();
            fr.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    /* Ham in ra carList theo thu tu tang dan bang brand name, neu brand name bang nhau thi so sanh price ra in ra theo thu tu giam dan
    check xem list Car va Brand co empty khong
    vì de bai yeu cau in danh sach theo thu tu tang dan brand name va neu name is same thi theo thu tu giam dan price
    nen se sort brand list truoc co nhieu ways, nhung ta co the dung TreeSet de sort
    class Brand implement Comparable va nhap condition de sort trong function compareTo
    sau do add data vo Set de sort bang cach dung for add het brand Set
    sau khi sort ta co Set brand da duoc sort
    gio ta can tham chieu 2 list car va brand qua brand ID
    nen ta dung 2 vong for 1 cai chay car list 1 cai chay brand list sorted
    neu 2 brandID bang nhau thi in ra
    
    */
    public void sortByBrandName() {
        if (this.isEmpty()) {
            System.out.println("Car list is empty");
            return;
        }
        if (bList.isEmpty()){
            System.out.println("Brand list is empty");
            return;
        }

        TreeSet<Brand> orderOfBrand = new TreeSet<>();

        for (int i = 0; i < bList.size(); i++) {
            orderOfBrand.add(bList.get(i));
        }

        printColHeader();
        for (Brand br : orderOfBrand) {
            for (int i = 0; i < this.size(); i++) {
                if (this.get(i).getBrandID().equals(br.getBrandID())) {
                    System.out.println(this.get(i).formatted());
                }
            }
        }
        printEndTable();
    }
    /*Ham in Car bang  1 phan Brand name
    check xem car va brand list co empty khong
    tao 2 bien boolean de check xem car hay brand co ton tai khong de in ra thong bao
    cho user nhap brandname
    vong for 1 de duyet tung phan tu trong Brand list de lay ra phan tu contain brand name dos khong, boolean brand name co ton tai
    neu co thi duyet tung phan tu trong car list, lay ID brand ID cua phan tu Brand so sah voi Brand ID cua car
    neu = thi in ra, boolean car co existed
    in ra thong bao neu car hay brand name khong ton tai
    */
    public void printByBrandName() {
        if (this.isEmpty()) {
            System.out.println("Car list is empty");
            return;
        }
        if (bList.isEmpty()){
            System.out.println("Brand list is empty");
            return;
        }

        String brandName = ConsoleInputter.getStr("Enter brand name to search").trim();
        boolean existedCar = false;

        printColHeader();
        for (int i = 0; i < bList.size(); i++) {
            if (bList.get(i).getBrandName().toUpperCase().contains(brandName.toUpperCase().trim())) {
                for (int j = 0; j < this.size(); j++) {
                    if (this.get(j).getBrandID().equals(bList.get(i).getBrandID())) {
                        System.out.println(this.get(j).formatted());
                        existedCar = true;
                    }
                }
                if (existedCar == false) {
                    System.out.println("Not Found");
                }
            }
        }
        printEndTable();
    }
    /* ham them car moi
    cho user nhap brandID, check regex
    dung indexOf de lay vi tri cua phan tu bang CarID
    neu pos>=0 co ngihia la duplicated ID bat user nhap lai
    cho user tu chon brandID theo danh sach cac brandID da co
    bang cach dung ConsoleInputter.objMenu(list cua brand de duoi dang array) va lay brandID
    Color bat buoc user phai nhap
    cho user nhap frame ID, kiem tra regex, neu dung thi
    duyet tung phan tu trong car list de xem frameID co duplicted khong, co thi bat user nhap lai
    engineid is same,
    gan gtri vo doi tuong car r add vao list
    */
    public void addNewCar() {
        String carID;
        boolean existed;
        int pos;
        do {
            carID = ConsoleInputter.getStr("Enter car ID").trim();
            pos = indexOf(new Car(carID));
            if (pos >= 0) {
                System.out.println("ID is duplicated");
            }
        } while (pos >= 0);

        String brandID = ((Brand) ConsoleInputter.objMenu(bList.toArray())).getBrandID().trim();

        String color;
        do {
            color = ConsoleInputter.getStr("Enter color");
            if (color.isEmpty()) {
                System.out.println("Color can not be empty");
            }
        } while (color.isEmpty());

        String frameID;
        do {
            frameID = ConsoleInputter.getStr("Enter frame ID", FRAMEID_PAT, "Frame ID must follow the format 'F00000'").trim();
            existed = false;
            for (int i = 0; i < this.size(); i++) {
                if (this.get(i).getFrameID().equals(frameID)) {
                    System.out.println("FrameID is duplicated");
                    existed = true;
                    break;
                }
            }
        } while (existed);

        String engineID;
        do {
            engineID = ConsoleInputter.getStr("Enter engine ID", ENGINEID_PAT, "Frame ID must follow the format 'F00000'").trim();
            existed = false;
            for (int i = 0; i < this.size(); i++) {
                if (this.get(i).getEngineID().equals(engineID)) {
                    System.out.println("EngineID is duplicated");
                    existed = true;
                    break;
                }
            }
        } while (existed != false);

        Car c = new Car(carID, brandID, color, frameID, engineID);
        this.add(c);
    }
    /*ham xoa car
    check xem List co empty khong
    cho user nhap ID muon xoa
    dung indexOf de lay vi tri cua doi tuong,
    neu pos<0 nghia la khong doi tuong do, in ra thong bao.
    nguoc lai, in ra thong tin doi tuong va ask user co want to delete khong, yes thi xoa
    */
    public void deleteCar() {
        if (this.isEmpty()) {
            System.out.println("Car list is empty");
            return;
        }

        String carID = ConsoleInputter.getStr("Enter car ID to remove");
        int pos = indexOf(new Car(carID));
        if (pos < 0) {
            System.out.println("This car does not exist!");
        } else {
            printColHeader();
            System.out.println(this.get(pos).formatted());
            printEndTable();
            boolean confirm = ConsoleInputter.getBoolean("Confirm for deleting");
            if (confirm == true) {
                this.remove(pos);
                System.out.println("Delete success");
            }
        }
    }
    /*Ham cap nhat thong tin Car
    check xem list car co trong khong
    cho user nhap ID muon update
    dung indexOf de lay vi tri cua doi tuong,
    neu pos<0 nghia la khong doi tuong do, in ra thong bao.
    nguoc lai, cho user nhap color, neu color empty thi khong update, otherwise, thi up
    cho 2 bien boolean confirm: dung de check xem co empty, co dung regex, co duplicated khong
    existed de xem co duplicated khong
    cho user nhap frameID
    first, check co empty khong, neu co thi confirm true, vi empty nghia la user khong update
    second nguoc lai neu, kiem tra xem frameID co dung regex khong, neu co confirm true, duyet tung phan tu trong list xem list co frameID duplicated khong
    neu trung thi se existed, va confirm thanh false
    third nguoc lai, in ra thong bao user can nhap dung regex
    
    neu existed thi in thong bao,
    nguoc lai, cap nhat frameID
    confirm != true;
    ENGINE IS SAME
    */
    public void updateCar() {
        if (this.isEmpty()) {
            System.out.println("Car list is empty");
            return;
        }

        String carID = ConsoleInputter.getStr("Enter car ID to update");
        int pos = indexOf(new Car(carID));
        if (pos < 0) {
            System.out.println("This car does not exist!");
        } else {
            String color = ConsoleInputter.getStr("Enter color");
            if (!color.isEmpty()) {
                this.get(pos).setColor(color);
            }
            boolean existed;
            boolean confirm;
            String frameID;
            do {
                confirm = false;
                existed = false;
                frameID = ConsoleInputter.getStr("Enter frame ID");
                if (frameID.isEmpty()) {
                    confirm = true;
                } else if (frameID.matches(FRAMEID_PAT)) {
                    confirm = true;
                    for (int i = 0; i < this.size(); i++) {
                        if (this.get(i).getFrameID().equals(frameID)) {
                            confirm = false;
                            existed = true;
                            break;
                        }
                    }

                    if (existed) {
                        System.out.println("Frame ID is duplicated");
                    } else {
                        this.get(pos).setFrameID(frameID);
                    }
                } else {
                    System.out.println("Frame ID must follow the format 'F00000'");
                }
            } while (confirm != true);

            String engineID;
            do {
                confirm = false;
                existed = false;
                engineID = ConsoleInputter.getStr("Enter engine ID");
                if (engineID.isEmpty()) {
                    confirm = true;
                } else if (engineID.matches(ENGINEID_PAT)) {
                    confirm = true;
                    for (int i = 0; i < this.size(); i++) {
                        if (this.get(i).getEngineID().equals(engineID)) {
                            confirm = false;
                            existed = true;
                            break;
                        }
                    }

                    if (existed) {
                        System.out.println("Engine ID is duplicated");
                    } else {
                        this.get(pos).setEngineID(engineID);
                    }
                } else {
                    System.out.println("Engine ID must follow the format 'E00000'");
                }
            } while (confirm != true);
        }
    }
    /*ham in ra phan tu co mau do user nhap
    check xem list co empty khong
    cho nguoi dung nhap color
    them bien boolean existed
    duyet tung phan tu in ra cac brand co mau do, cho existed bang true
    neu existed == false thi in ra thong bao
    */
    public void printBySpecificColor() {
        if (this.isEmpty()) {
            System.out.println("Car list is empty");
            return;
        }

        String color = ConsoleInputter.getStr("Enter color");
        boolean existed = false;

        printColHeader();
        for (int i = 0; i < this.size(); i++) {
            if (this.get(i).getColor().equalsIgnoreCase(color)) {
                System.out.println(this.get(i).formatted());
                existed = true;
            }
        }
        if (existed == false) {
            System.out.println("You entered the wrong color name or there are no cars of that color.");
        }
        printEndTable();
    }
    /* ham luu list vao file
    check xem list co empty khong
    try cacth de tranh IOE
    dung PrintWirter(ten file)
    cho chay tung phan tu bang for
    in cac phan tu thanh tung line bang println
    close PrintWriter
    In ra thong bao success
    */
    public void saveFile(String fName) {
        if (this.isEmpty()) {
            System.out.println("Car list is empty");
            return;
        }

        try {
            PrintWriter pw = new PrintWriter(fName);
            for (int i = 0; i < this.size(); i++) {
                pw.println(this.get(i));
            }
            pw.close();
            System.out.println("Data have been saved.");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}//class CarList
