import java.util.Scanner;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.util.InputMismatchException;

public class projectside {
    public static void main(String[] args) throws Exception{
        Scanner scnr = new Scanner(System.in);
        String filename;
        ArrayList<Song> songlist = new ArrayList<>();
        System.out.println("Enter the name of the file with the song list. To create a new file, enter new:");
        filename = scnr.nextLine();
        while(true){
        if (filename.matches("new")){
            //Create the new file w/name
            System.out.println("Enter a name for the new file:");
            filename = scnr.nextLine();
            Path filePath = Path.of(filename);
            String content = "";
            Files.writeString(filePath, content);
            System.out.println("File Created"); 

        }else{
            //Try the pre-named file to see if it exists
            File file = new File(filename);
            try(Scanner filescnr = new Scanner(file)){
                System.out.println("File Found");
                //Reads the formatted file and puts the songs into the songlist array
                while(filescnr.hasNextLine()){
                    String title = filescnr.nextLine();
                if (title.isEmpty()) {
                continue; 
                }
        
                //Check if the artist and genre lines exist 
                if (!filescnr.hasNextLine()) break;
                String artist = filescnr.nextLine().trim();
        
                if (!filescnr.hasNextLine()) break;
                String genre = filescnr.nextLine().trim();

                Song newSong = new Song();
                newSong.setTitle(title);
                newSong.setArtist(artist);
                newSong.setGenre(genre);
                songlist.add(newSong);
                }
            }//You didn't find the file sends back to the start
            catch(FileNotFoundException e){
                System.out.println("File not found: " + e.getMessage());
                System.out.println("Enter the name of the file with the song list. To create a new file, enter new:");
                filename = scnr.nextLine();
                continue;

            }
        }
        break;
        }  
        
        //Menu while loop to print the options
        while(true){
        System.out.println("File: "+ filename);
        //Display the menu
        int select = 0;
        System.out.println("Select an option:\n1. Display List\n2. Add Song\n3. Remove Song\n4. Close");

        //Check if the input is an Int
        try {
                select = scnr.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number 1-4.");
                scnr.next(); 
            }

        //1.display list
        if(select ==1){
            int i = 1;
            for (Song s : songlist){
            System.out.println(i+". " + s.toString()); 
            i++;
            }

        //2. add song
        }else if(select ==2){
        Song tempsong = new Song();
        System.out.println("Enter the name of the song");
        scnr.nextLine();
        tempsong.setTitle(scnr.nextLine());
        System.out.println("Enter the artist of the song");
        tempsong.setArtist(scnr.nextLine());
        System.out.println("Enter the genre of the song");

        tempsong.setGenre(scnr.nextLine());

        System.out.println(tempsong.toString());
        songlist.add(tempsong);

        //3. remove song
        }else if(select ==3){
            System.out.println("Enter the song number that you would like to remove");
            int i = 1;
            for (Song s : songlist){
            System.out.println(i+". " + s.toString()); 
            i++;
            }
            songlist.remove(scnr.nextInt()-1);
            

        //4. close
        }else if(select ==4){

        break;
        }
        }
        scnr.nextLine();
        while(true){
        System.out.println("Would you like to save your changes? (y/n)");
        String ans = scnr.nextLine();
        //Save changes
        if(ans.equalsIgnoreCase("y")){
        FileOutputStream filestream = new FileOutputStream(filename);
        PrintWriter writer = new PrintWriter(filestream);
        for (Song s : songlist){
            writer.println(s.getTitle());
            writer.println(s.getArtist());
            writer.println(s.getGenre()); 
        }
        writer.close();
        
        break;
        //Do not save changes
        }else if(ans.equalsIgnoreCase("n")){
        break;
        }
        }
        scnr.close();
    }
    
}
