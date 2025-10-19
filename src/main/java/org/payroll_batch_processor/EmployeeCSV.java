package org.payroll_batch_processor;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class EmployeeCSV {

    private static final String[] FIRST_NAMES = {
            "Aaditya", "Advait", "Abhay", "Abhinav", "Ajinkya", "Akshay", "Amey", "Aniket", "Aniruddha",
            "Arvind", "Atharva", "Avinash", "Ayush", "Bhaskar", "Bipin", "Brijesh", "Chaitanya", "Chandan", "Chinmay",
            "Darshan", "Devendra", "Dhananjay", "Digvijay", "Dinesh", "Dipak", "Durvesh", "Dhaval", "Dhruv", "Eknath",
            "Ganesh", "Gaurav", "Girish", "Gopal", "Harsh", "Hemant", "Hriday", "Hrishikesh", "Indraneel", "Jayant",
            "Jaideep", "Jayan", "Jitesh", "Kabir", "Kunal", "Kiran", "Kaustubh", "Kartik", "Kedar", "Kshitij",
            "Lalit", "Laxman", "Mahesh", "Mandar", "Manish", "Manoj", "Mayur", "Milind", "Mihir", "Mohan",
            "Nachiket", "Nikhil", "Nilesh", "Nishant", "Omkar", "Ojas", "Parag", "Parth", "Piyush", "Prakash",
            "Pranav", "Prasad", "Prathamesh", "Prem", "Pushkar", "Rachit", "Raghav", "Rajesh", "Ramesh", "Rohan",
            "Rudra", "Sachin", "Sagar", "Sahil", "Samar", "Samarth", "Sameer", "Sanket", "Shreyas",
            "Siddharth", "Soham", "Sudarshan", "Sushant", "Tanay", "Tanmay", "Tejas", "Tushar", "Uday", "Utkarsh",
            "Vaibhav", "Varun", "Vedant", "Vignesh", "Vijay", "Vikas", "Vinay", "Viraj", "Vishal",
            "Yash", "Yogesh", "Yuvraj", "Zubin",

            "Aarohi", "Aditi", "Aishwarya", "Anagha", "Ananya", "Ankita", "Anuja", "Apeksha", "Apurva",
            "Archana", "Asmita", "Avani", "Bela", "Bhavana", "Bhumika", "Charulata", "Charvi", "Chhaya", "Damini",
            "Deepali", "Devika", "Dhara", "Disha", "Diya", "Drushti", "Durga", "Eesha", "Ekta", "Gauri",
            "Gayatri", "Harshada", "Hemangi", "Hiral", "Indira", "Ira", "Ishita", "Ishwari", "Janhavi", "Jaya",
            "Jigyasa", "Jyoti", "Kajol", "Kalpana", "Kalyani", "Kamakshi", "Kanchan", "Kavita", "Kirti", "Komal",
            "Ketaki", "Kshama", "Kshitija", "Lata", "Laxmi", "Leena", "Madhura", "Mahika", "Maitreyi", "Manasi",
            "Manasvi", "Manju", "Meena", "Meera", "Mitali", "Mona", "Mrunal", "Mukta", "Naina", "Nandini",
            "Navya", "Nidhi", "Niharika", "Nilima", "Nisha", "Padmaja", "Pallavi", "Prachi",
            "Prajakta", "Pranali", "Pranita", "Priyanka", "Purva", "Rachana", "Radhika", "Ranjita", "Rati", "Revati",
            "Riddhi", "Rohini", "Rucha", "Rutuja", "Saanvi", "Sadhana", "Sakshi", "Sanjana", "Sayali", "Shital",
            "Shravani", "Siddhi", "Smita", "Sneha", "Sonal", "Suhana", "Sulochana", "Sunita",
            "Supriya", "Swati", "Tanvi", "Tara", "Tejal", "Trisha", "Trupti", "Uma", "Urmila", "Urvi",
            "Vaishali", "Varsha", "Vasudha", "Vedika", "Vibha", "Vidya", "Vinaya", "Yamini", "Yashashri", "Yogita",
            "Zoya"
    };

    private static final String[] LAST_NAMES = {
            "Aher", "Ahirrao", "Angre", "Apte", "Babar", "Bhosale", "Borade", "Chalke", "Chavan", "Dabade",
            "Dalvi", "Damle", "Dangat", "Deshmukh", "Deshpande", "Dhere", "Dhumal", "Gaikwad", "Garud",
            "Ghadge", "Ghorpade", "Godbole", "Gokhale", "Holkar", "Ingale", "Jadhav", "Jagtap",
            "Kadam", "Kagde", "Kakade", "Kale", "Kamat", "Kanade", "Kank", "Kardile", "Karpe", "Kashid",
            "Khot", "Kirdat", "Kulkarni", "Kumbhar", "Kute", "Limaye", "Londhe", "Mahadik", "Mane", "Mankar",
            "Marathe", "More", "Mohite", "Mulgund", "Nalawade", "Nimbalkar", "Nikam", "Pai", "Palande", "Palkar",
            "Pansare", "Paranjape", "Parit", "Patil", "Pawar", "Phadtare", "Pisal", "Pradhan", "Punekar", "Rane",
            "Rasane", "Rathod", "Raut", "Sabale", "Sardesai", "Satam", "Sawant", "Shah", "Shinde", "Shirke",
            "Shirsat", "Sutar", "Tambe", "Thakur", "Thorat", "Tipnis", "Tobare", "Upadhye",
            "Wagh", "Waghmare", "Zalake", "Zende", "Suryavanshi"
    };

    public static void main(String[] args) {
        generateEmployeeCSVInResources("employee.csv", 10000);
    }

    public static void generateEmployeeCSVInResources(String fileName, int recordCount) {
        Random random = new Random();

        String resourcesPath = getResourcesFolderPath();
        Path filePath = Paths.get(resourcesPath, fileName);

        try {
            if (Files.exists(filePath)) {
                System.out.println("File already exists. Updating...");
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath.toFile()))) {
                writer.write("id,name,salary");
                writer.newLine();
                for (int i = 1; i <= recordCount; i++) {
                    String firstName = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
                    String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
                    String fullName = firstName + " " + lastName;
                    int salary = 30000 + random.nextInt(120000);

                    writer.write(i + "," + fullName + "," + salary);
                    writer.newLine();
                }
                System.out.println("CSV file '" + fileName + "' created/updated successfully!");
                System.out.println("Location: " + filePath.toAbsolutePath());
                System.out.println("Total records: " + recordCount);
            }

        } catch (IOException e) {
            System.err.println("Error writing CSV file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static String getResourcesFolderPath() {
        String currentDir = System.getProperty("user.dir");
        return currentDir + File.separator + "src" + File.separator +
                "main" + File.separator + "resources";
    }
}
