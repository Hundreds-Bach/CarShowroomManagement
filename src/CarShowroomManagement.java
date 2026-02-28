
import model.BrandList;
import model.CarList;
import tool.ConsoleInputter;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Hundreds
 */
public class CarShowroomManagement {

    public static void main(String[] args) {
        // cac file chuong trinh
        String brandFile = ".\\data\\brands.txt";
        String carFile = "./data/cars.txt";
        // chuan bi 2 danh sach
        // cho data vao 2 danh sach
        BrandList bL = new BrandList();
        bL.readFile(brandFile);
        CarList cL = new CarList(bL); 
        cL.readFile(carFile);

        int choice;
        boolean changed = false;
        String[] options = {
            "List all brands",
            "Add a new brand",
            "Search for a brand by ID",
            "Update a brand by ID",
            "List all brands with prices less than or equal to an input value",
            "List all cars in ascending order of brand names",
            "Search cars by partial brand name match",
            "Add a new car",
            "Remove a car by ID",
            "Update a car by ID",
            "List all cars by a specific color",
            "Save data to files",
            "Quit program"
        };

        do {
            choice = ConsoleInputter.intMenu(options);
            switch (choice) {
                case 1:
                    bL.printAll();
                    break;
                case 2:
                    bL.addNewBrand();
                    changed = true;
                    break;
                case 3:
                    bL.printByID();
                    break;
                case 4:
                    bL.updateByID();
                    changed = true;
                    break;
                case 5:
                    bL.printByPriceLess();
                    break;
                case 6:
                    cL.sortByBrandName();
                    break;
                case 7:
                    cL.printByBrandName();
                    break;
                case 8:
                    cL.addNewCar();
                    changed = true;
                    break;
                case 9:
                    cL.deleteCar();
                    changed = true;
                    break;
                case 10:
                    cL.updateCar();
                    changed = true;
                    break;
                case 11:
                    cL.printBySpecificColor();
                    break;
                case 12:
                    bL.saveFile(brandFile);
                    cL.saveFile(carFile);
                    System.out.println("Save file success");
                    changed = false;
                    break;
                case 13:
                    if (changed) {
                        boolean res = ConsoleInputter.getBoolean("Data changed. Save file?");
                        if (res) {
                            bL.saveFile(brandFile);
                            cL.saveFile(carFile);
                        }
                    }
                    System.out.println("Bye.");
                    break;
            }
        } while (choice != options.length);

    }
}
