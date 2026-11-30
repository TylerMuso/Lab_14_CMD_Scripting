import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class FileScan
{
    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser("src");
        File selectedFile;
        Scanner inFile;

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        if(args.length > 0)
        {
            selectedFile = new File(args[0]);
        }
        else
        {
            int result = chooser.showOpenDialog(null);

            if(result == JFileChooser.APPROVE_OPTION)
            {
                selectedFile = chooser.getSelectedFile();
            }
            else
            {
                IO.println("No file was selected.");
                return;
            }
        }

        try
        {
            inFile = new Scanner(selectedFile);

            IO.println("\nFile Contents:");
            IO.println("----------------------------------------");

            while(inFile.hasNextLine())
            {
                String line = inFile.nextLine();

                IO.println(line);

                lineCount++;

                String[] words = line.trim().split("\\s+");

                if(!line.trim().isEmpty())
                {
                    wordCount += words.length;
                }

                charCount += line.length();
            }

            inFile.close();

            IO.println("\nFile Summary Report");
            IO.println("----------------------------------------");
            IO.println("File Name: " + selectedFile.getName());
            IO.println("Number of Lines: " + lineCount);
            IO.println("Number of Words: " + wordCount);
            IO.println("Number of Characters: " + charCount);
        }
        catch(FileNotFoundException e)
        {
            IO.println("File could not be found!");
        }
    }
}