# CarShowroom Management System

A console-based Java application for managing car brands and inventory in a car showroom. This program allows you to perform CRUD operations on car brands and vehicles with filtering and sorting capabilities.

## Features

### Brand Management
-  List all car brands with details (ID, name, sound brand, price)
-  Add new car brands
-  Search for brands by ID
-  Update brand information
-  Filter brands by maximum price

### Car Management
-  List all cars in the inventory
-  Add new cars to inventory
-  Delete cars by ID
-  Update car information
-  Search cars by partial brand name match
-  Sort cars by brand name in ascending order
-  Filter cars by specific color

### Data Management
-  Load brand and car data from text files
-  Save changes to files
-  Persistent data storage

## Project Structure

```
CarShowroom/
├── src/
│   ├── CarShowroomManagement.java    # Main entry point
│   ├── model/
│   │   ├── Brand.java                # Brand data model
│   │   ├── BrandList.java            # Brand collection management
│   │   ├── Car.java                  # Car data model
│   │   └── CarList.java              # Car collection management
│   └── tool/
│       └── ConsoleInputter.java       # User input utilities
├── data/
│   ├── brands.txt                    # Brand data source
│   └── cars.txt                      # Car data source
├── build.xml                         # Build configuration (NetBeans)
├── manifest.mf                       # JAR manifest
└── nbproject/                        # NetBeans project configuration
```

## Prerequisites

- Java JDK 8 or higher
- NetBeans (optional - can compile and run with command line)

## Installation & Setup

1. Clone the repository
2. Open the project in NetBeans or compile from command line:
   ```bash
   javac -d build/classes src/**/*.java
   ```

## Usage

Run the program:
```bash
java -cp build/classes CarShowroomManagement
```

Or using NetBeans: Press F6 to run the project

### Main Menu Options

1. **List all brands** - Display complete brand inventory
2. **Add a new brand** - Create new car brand entry
3. **Search for a brand by ID** - Find specific brand
4. **Update a brand by ID** - Modify brand details
5. **List brands by max price** - Filter brands by price threshold
6. **Sort cars by brand name** - Display cars sorted alphabetically by brand
7. **Search cars by brand name** - Find cars matching partial brand name
8. **Add a new car** - Add vehicle to inventory
9. **Remove a car by ID** - Delete car from inventory
10. **Update a car by ID** - Modify car details
11. **List cars by color** - Filter vehicles by color
12. **Save data to files** - Persist all changes
13. **Quit program** - Exit application

## Data File Format

### brands.txt
```
BrandID | BrandName | SoundBrand | Price
```
Example:
```
B001 | Toyota | JPN | 650000000
B002 | Honda | JPN | 550000000
```

### cars.txt
```
CarID | BrandID | Color | FrameID | EngineID
```
Example:
```
C001 | B001 | Red | FR001 | EN001
C002 | B002 | Blue | FR002 | EN002
```

## Key Classes

- **Brand**: Represents a car brand with ID, name, sound (origin), and price
- **BrandList**: Manages collection of brands with search, add, update, and sort operations
- **Car**: Represents a car with ID, brand reference, color, frame ID, and engine ID
- **CarList**: Manages collection of cars with filtering and search capabilities
- **ConsoleInputter**: Provides utilities for menu display and user input validation

## Notes

- Data changes are only saved when explicitly selected from the menu
- The program will prompt to save unsaved changes before exiting
- All searches are case-sensitive
- Files are read from the `data/` directory at startup

## Author

Tran Khoa Bach (SE192054)

## License

Educational project for software engineering coursework
