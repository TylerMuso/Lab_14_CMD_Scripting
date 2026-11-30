import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver
{
    public static void main(String[] args)
    {
        Scanner pipe = new Scanner(System.in);

        ArrayList<String> records = new ArrayList<String>();

        String firstName = "";
        String lastName = "";
        String email = "";
        String fileName = "";
        String idNumber = "";

        int yearOfBirth = 0;
        int recordNumber = 1;

        boolean moreRecords = true;

        IO.println("Data Saver");
        IO.println("----------------------------------------");

        do
        {
            IO.println("\nEnter Information for Record " + recordNumber);

            firstName = SafeInput.getNonZeroLenString(pipe, "First Name");
            lastName = SafeInput.getNonZeroLenString(pipe, "Last Name");
            email = SafeInput.getNonZeroLenString(pipe, "Email");
            yearOfBirth = SafeInput.getRangedInt(pipe, "Year of Birth", 1000, 9999);

            idNumber = String.format("%06d", recordNumber);

            String record = firstName + ", " + lastName + ", " + idNumber + ", " + email + ", " + yearOfBirth;

            records.add(record);

            recordNumber++;

            IO.println("\nRecord added successfully!");

            moreRecords = SafeInput.getYNConfirm(pipe, "Would you like to enter another record?");

        }while(moreRecords);

        IO.println("\nTotal Records: " + records.size());

        fileName = SafeInput.getNonZeroLenString(pipe, "\nEnter the CSV file name");

        if(!fileName.toLowerCase().endsWith(".csv"))
        {
            fileName += ".csv";
        }

        File outputFile = new File("src", fileName);

        try
        {
            PrintWriter outFile = new PrintWriter(outputFile);

            for(String record : records)
            {
                outFile.println(record);
            }

            outFile.close();

            IO.println("\nData successfully saved!");
            IO.println("File Name: " + fileName);
            IO.println("File Location: " + outputFile.getAbsolutePath());
        }
        catch(FileNotFoundException e)
        {
            IO.println("Error creating the file!");
        }

        pipe.close();
    }
}