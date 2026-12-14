package CS_Project;
import java.util.Scanner;
import java.util.stream.Stream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class Main{
public static void main(String[] args)
    {
        Scanner bun=new Scanner(System.in);
        TriangleChar a;

        System.out.println("Enter the file name, or enter 'new' to make a new character");
        while(true){
            //Path dir = Path.of("CS_Project/"); // Replace with your folder path
        /*try (Stream<Path> stream = Files.list(dir)) {
            stream.forEach(System.out::println);
        } catch (IOException e) {
            e.printStackTrace();
        }*/
            String b=bun.next();
            if(b.compareTo("new")==0){
                //use default constructor to
                System.out.println("Enter new file name");
                String temp=bun.next();
                a=new TriangleChar(temp);
            }
            else if(Files.exists(Path.of("CS_Project/"+b))){
                
                a= new TriangleChar(Path.of("CS_Project/"+b));
                break;
            }
            else{
                System.out.println("Error: file does not exist");
                continue;
            }

            break;
        }
/* 
        while(true){
            String c=bun.next();
            if(c.compareTo("new")==0){
                a=new TriangleChar();
                break;
            }
            if(Files.isRegularFile(Path.of(c))){
                //File
            }
            else{
                System.out.println("Error: File not found");
                continue;
            }
            break;
        }
            */
        //implement a way for the user to select the file, check if the file exists, or make a new character file

        //a.rolldice();
        while(true){
            System.out.println("1. Roll Dice\n2. Display Character information\n3. Add Demerits\n4. Edit Character\nenter q to quit");
                //System.out.println("Would you like to roll again?\nEnter y for yes or n for no");
                System.out.println("Please select a numbered option");
                String temp=bun.next();
                switch (temp){
                    case "1":
                        a.rolldice();
                        continue;
                    case "2":
                        a.displayinfo();
                        continue;
                    case "3":
                        a.adddemerit();
                        continue;
                    case "4":
                        a.editcharacterinfo();
                        continue;
                    case "q":
                        break;
                    default:
                        System.out.println("Invalid Input\n");
                        continue;
                }
                /*if(temp.compareTo("y")==0){
                    a.rolldice();
                    continue;
                }
                else if(temp.compareTo("n")==0){
                }
                else{
                System.out.println("Invalid Input\n");
                continue;
                
            }
            */
            break;
        }
        while(true){
            System.out.println("Would you like to save any changes to your character? Enter y for yes or n for no\n");
            String n=bun.next();
            if(n.compareTo("y")==0){
                a.savechar();
            }
            else if(n.compareTo("n")==0){

            }
            else{
                System.out.println("Error: Invalid Input");
                continue;
            }

            break;
        }
        bun.close();
}
}


//implement a menu that will ask the user to enter prompts to select options
//planned options: Roll dice, display character information, edit character information