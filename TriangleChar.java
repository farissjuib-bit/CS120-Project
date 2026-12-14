package CS_Project;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class TriangleChar {
    private final static int tri = 3;

    private String filename;

    private String name;
    private String title;
    private String standing;

    private int commendations;
    private int demerits;

    private final static String[] titlelist={"Trainee","Associate","Sr. Associate","Assistant Director","Director","Regional Director","Vice President","Senior VP","Executive VP","Chair"};

    private final static String[] competency = {"","","A3","","","D4","","","G3","","","J3","","","N3","","","Q3","","","T3","","","W8","","","Y2","","",""};
    private final static String[] reality = {"C4","","","L11","","","","E2","","O4","","","","T6","","V2","","","","X3","","H5","","","","E3","","","",""};
    private final static String[] anomaly = {"H4","H3","","","U2","","X2","","","","N1","","Q2","","","","L10","","G8","","","","A7","","","","","","",""};

    private final static String[] standinglist = {"Good Standing","Needs Improvement","That Employee","Alone at Lunch","Target of Passive Aggression","Disinvited to Parties","We Had Such High Hopes For You","There is Still Time to Change","Please do not do this","Frozen Yogurt Room Blacklist"};

    private int[] track = new int[3];

    private boolean sixside;

    private final int[] origQA = new int[9];
    private int[] QA = new int[9];

    private String description;


    //for actual constructor, input File instead of Scanner to preserve file name;

    private TriangleChar(){
        this.filename="placeholder.txt";
        //default constructor, will not be used
        this.name="placeholder";
        this.commendations=0;
        this.demerits=1;
        if(demerits>10){
            this.standing=standinglist[10];
        }
        else if(demerits>-1){
            this.standing=standinglist[demerits];
        }
        else{
            this.standing=standinglist[0];
        }
        for(int i=0;i<tri;i++){
            this.track[i]=5;
        }
        if(this.track[2]>4){
        this.sixside=true;
        }
        for(int i=0;i<9;i++){
            origQA[i]=5;
            QA[i]=3;
        }
        this.title=findtitle(this.track[0]);
        this.description="Placeholder";
    }

    public TriangleChar(Path Char){
        this.filename=Char.getFileName().toString();
        try{
        Scanner g=new Scanner(Char);
        this.name=g.nextLine();
        this.commendations=g.nextInt();
        this.demerits=g.nextInt();
        for(int i=0;i<tri;i++){
            this.track[i]=g.nextInt();
        }
        for(int i=0;i<this.origQA.length;i++){
            this.origQA[i]=g.nextInt();
        }
        g.nextLine();
        this.description=g.nextLine();
        g.close();
        }
        catch (IOException e){
            System.out.println("Error making character, pls panic");
        }
        if(demerits>10){
            this.standing=standinglist[10];
        }
        else if(demerits>-1){
            this.standing=standinglist[demerits];
        }
        else{
            this.standing=standinglist[0];
        }
        if(this.track[2]>4){
        this.sixside=true;
        }
        for(int i=0;i<9;i++){
            this.QA[i]=this.origQA[i];
        }
        this.title=findtitle(this.track[0]);
    }

    public TriangleChar(String b){
        Scanner v=new Scanner(System.in);
        this.filename=b;
        editname();
        editcommendations();;
        editdemerits();
        //System.out.println("Enter anything to start inputting track information, and enter q when done");
        //waitforinput();
        while(true){
            System.out.println("Enter anything to start inputting track information, and enter q when done");
            String temp=v.nextLine();
            if(temp.compareTo("q")==0){
                break;
            }
            else{
                edittrack();
            }
        }
        //edittrack();
        //System.out.println("Enter value for each Quality Assurance, and enter q when done");
        //waitforinput();
        while(true){
            System.out.println("Enter anything to start inputting Quality Assurance, and enter q when done");
            String temp=v.nextLine();
            if(temp.compareTo("q")==0){
                break;
            }
            else{
                editQA();
            }
        }
        //editQA();
        editdescription();
        this.title=findtitle(this.track[0]);
        if(this.demerits>10){
            this.standing=standinglist[10];
        }
        else if(demerits>-1){
            this.standing=standinglist[demerits];
        }
        else{
            this.standing=standinglist[0];
        }
    }

    private List<Integer> dice(){
        Random ran=new Random();
        Scanner a=new Scanner(System.in);
        List<Integer> dice = new ArrayList<>();
         
        for(int i=0;i<6;i++){
            dice.add(ran.nextInt(1,5));
            //System.out.println(dice.get(i));
        }
        /* 
       for(int i=0;i<3;i++){
        dice.add(3);
       }
       for(int i=3;i<6;i++){
        dice.add(0);
       }
       */ //This is for testing the Triscendence function
        if(sixside){
            while(true){
                System.out.println("Would you like to roll your additional die?\nEnter y for yes or n for no");
                String temp=a.next();
                if(temp.compareTo("y")==0){
                    dice.add(ran.nextInt(1,7));
                }
                else if(temp.compareTo("n")==0){
                }
                else{
                System.out.println("Invalid Input\n");
                continue;
            }
            break;
        }
    }
        //System.out.println(dice.size()
        return dice;
    }

    public void rolldice(){
        //Implement asking the user if they want to roll the 6 dice
        List<Integer> dice=dice();
        Scanner b=new Scanner(System.in);
        printroll(dice);
        //System.out.print(dice.size());
        //System.out.println("Would you like to spend quality points to change this?\nEnter y for yes or n for no.");
        while(true){
            System.out.println("Would you like to spend quality points to change this?\nEnter y for yes or n for no.");

            String temp=b.next();
            if(temp.compareTo("y")==0){
                //call method to change dice value
                //call printroll with updated dice
                changedice(dice);
                System.out.println("Updated dice is now:");
                printroll(dice);
                chaoscalc(dice,false);
            }
            else if(temp.compareTo("n")==0){
                chaoscalc(dice,true);
            }
            else{
                System.out.println("Invalid Input\n");
                continue;
            }
            break;
        }
    }

    private void printroll(List<Integer> dice){
        boolean wasrolled=false;
        if(dice.size()>6){
            wasrolled=true;
        }
        System.out.println("You Rolled:");
        System.out.print(dice.get(0));
        for(int i=1;i<dice.size();i++){
            if(i==6 && wasrolled){
                continue;
            }
            System.out.printf(", %d",dice.get(i));
        }
        System.out.println("");
        if(wasrolled){
            System.out.print("7. Six-sided dice: ");
            System.out.print(dice.get(6));
            System.out.println("");
        }
    }

    private int chaoscalc(List<Integer> dice,boolean nochange){
        int count=0;
        for(int i=0;i<dice.size();i++){
            if(dice.get(i)==3){
                count++;
            }
            else if(dice.get(i)==6){
                count++;
                count++;
            }
        }
        if(count==tri && nochange){
            //call triscendence
            System.out.printf("You rolled %d threes\n",count);
            System.out.println("There was 0 chaos generated, and you triggered Triscendence!!!");
            triscendence(dice);
            return 0;
        }
        else if(count==7 && nochange){
            System.out.printf("You rolled %d threes\n",count);
            System.out.printf("There was 0 chaos generated, and you trigger UNL3ASH!\n");
            //call unleash
            return 0;
        }
        else if(count%3==0 && count!=0){
            //no chaos created
            System.out.printf("You rolled %d threes\n",count);
            System.out.println("No chaos was created!");
            return 0;
        }
        else{
            //calculate chaos
            int chaos=0;
            if(dice.size()==7){
                chaos=7-count;
            }
            else{
                chaos=6-count;
            }
            System.out.printf("You roll %d threes\n",count);
            System.out.printf("There was %d chaos generated\n",chaos);
            if(count==0){
                System.out.println("Critical Fail!!!");
            }
            return count;
        }
        //change this into a switch statement, scratch that, I need the bool value
    }

    private void triscendence(List<Integer> dice){
        Scanner a=new Scanner(System.in);
        System.out.println("Would you like to:\n1. Add any number of 3s to your roll.\n2. Replace any 3 spent Quality Assurance Points.\n3. Receive three Commendations\nInput the number corresponding to your selection.");
        //String temp=a.next();
        while(true){
            switch (a.next()){
                case "1":
                    //method to add 3 to rolls
                    System.out.println("How many 3s would you like to add?");
                    while(!a.hasNextInt()){
                        System.out.println("Invalid Input, please enter a valid number");
                        a.next();
                    }
                    int g=a.nextInt();
                    printroll(dice);
                    System.out.printf("You are adding %d threes to this\n", g);
                    for(int i=0;i<g;i++){
                        dice.add(3);
                    }
                    //printroll(dice);
                    break;
                case "2":
                    outer:
                    for(int i=0;i<3;i++){
                        while(true){
                            int temp1=selectQA();
                            if(temp1==-1){
                                break outer;
                            }
                        if(this.QA[temp1]<this.origQA[temp1]){
                            this.QA[temp1]+=1;
                        }
                        else{
                            System.out.println("Error: Selected Quality Assurance is already at Max Level, please select another Quality Point");
                            waitforinput();
                            continue;
                        }
                        break;
                    }
                    }

                    System.out.println("Quality Assurance Points have been replenished");
                    //method to replenish QAs
                    break;
                case "3":
                    System.out.println("Added 3 commendations");
                    this.commendations+=3;
                    break;
                default:
                    System.out.println("Error: Invalid Input, please select a valid number from 1 to 3");
                    //a.next();
                    continue;

            }
            break;
        }
    }

    private int selectQA(){
        Scanner a = new Scanner(System.in);
        System.out.printf("1. Attentiveness(current %d : max %d)\n2. Duplicity(current %d : max %d)\n3. Dynamism(current %d : max %d)\n4. Empathy(current %d : max %d)\n5. Initiative(current %d : max %d)\n6. Persistence(current %d : max %d)\n7. Presence(current %d : max %d)\n8. Professionalism(current %d : max %d)\n9. Subtlety(current %d : max %d)\n",this.QA[0],this.origQA[0],this.QA[1],this.origQA[1],this.QA[2],this.origQA[2],this.QA[3],this.origQA[3],this.QA[4],this.origQA[4],this.QA[5],this.origQA[5],this.QA[6],this.origQA[6],this.QA[7],this.origQA[7],this.QA[8],this.origQA[8]);
        System.out.println("Please select the number corresponding to your choice, or enter q to quit");
        while(!(a.hasNextInt() || a.hasNext("q"))){
            System.out.println("Invalid Input, please enter a valid number or enter q to quit");
            a.next();
        }
        if(a.hasNext("q")){
            a.next();
            return -1;
        }
        int temp=a.nextInt();
        if(temp<1 || temp>9){
            System.out.println("Invalid number, please enter a valid number");
            waitforinput();
            return selectQA();
        }
        return (temp-1);
    }

    public void displayinfo(){
        /*
        display name, title, standing, commendations, demerits, track, quality assurance point, description
         */
        System.out.printf("\n\nName: %s\nTitle: %s\nStanding: %s\nCommendations: %d\nDemerits: %s\n\nTracks\nCompetency: %d out of 30\nReality: %d out of 30\nAnomaly: %d out of 30\n\nQuality Assurances\nAttentiveness(current %d : max %d)\nDuplicity(current %d : max %d)\nDynamism(current %d : max %d)\nEmpathy(current %d : max %d)\nInitiative(current %d : max %d)\nPersistence(current %d : max %d)\nPresence(current %d : max %d)\nProfessionalism(current %d : max %d)\nSubtlety(current %d : max %d)\n\nDescription: %s\n\n",this.name, this.title, this.standing, this.commendations, this.demerits,this.track[0],this.track[1],this.track[2],this.QA[0],this.origQA[0],this.QA[1],this.origQA[1],this.QA[2],this.origQA[2],this.QA[3],this.origQA[3],this.QA[4],this.origQA[4],this.QA[5],this.origQA[5],this.QA[6],this.origQA[6],this.QA[7],this.origQA[7],this.QA[8],this.origQA[8],this.description);
        System.out.println("You have access to the following pages");
        System.out.printf("Competency: ");
        printtrack(this.competency,0);
        System.out.printf("Reality: ");
        printtrack(this.reality,1);
        System.out.printf("Anomaly: ");
        printtrack(this.anomaly,2);
        System.out.println();
        waitforinput();
    }

    private void printtrack(String[] track,int b){
        for(int i=0;i<this.track[b];i++){
            if(track[i].compareTo("")==0){
                continue;
            }
            else{
                System.out.printf("%s ",track[i]);
            }
        }
        System.out.println();
    }

    public void adddemerit(){
        Scanner a=new Scanner(System.in);
        System.out.println("How many demerits are being added?");
        while(!a.hasNextInt()){
                        System.out.println("Invalid Input, please enter a valid number");
                        a.next();
                    }
        this.demerits+=a.nextInt();
    }

    public void waitforinput(){
        Scanner a=new Scanner(System.in);
        System.out.println("Press enter to continue");
        a.nextLine();
    }

    private void changedice(List<Integer> dice){
        Scanner a=new Scanner(System.in);
        outerloop:
        while(true){
        System.out.println("Which dice would you like to change");
        //waitforinput();
        //System.out.printf("1. %d\n2. %d\n3. %d\n4. %d\n5. %d\n6. %d\n",dice.get(0));
        for(int i=0;i<6;i++){
            System.out.printf("%d. %d\n",i+1,dice.get(i));
        }
        if(dice.size()>6 && this.sixside){
            System.out.printf("six-sided die. %d\n",dice.get(6));
        }
        int dicenum=0;
        while(true){
        while(!a.hasNextInt()){
                        System.out.println("Invalid Input, please enter a valid number");
                        a.next();
                    }
                    dicenum=a.nextInt();
                    if(dicenum<1 || dicenum>dice.size()){
                        System.out.println("Invalid number, please enter a valid number");
                        continue;
                    }
                    break;
                }
                dicenum-=1;
        int b=selectQA();
        if(this.QA[b]<1){
            System.out.println("Error: not enough Quality Points");
            continue;
        }
        if(b==-1){
            while(true){
            System.out.println("Would you like to select different dice to change, or would you llke to quit? Enter c to choose a different die, or enter q to quit");
            String n=a.next();
            if(n.compareTo("c")==0){
                continue outerloop;
            }
            else if(n.compareTo("q")==0){
                break outerloop;
            }
            else{
                System.out.println("Invalid input");
            }
        }
        }
        System.out.println("What number would you like to change the die to?");
        if(dicenum<6){
        while(true){
            int g=0;
        while(!a.hasNextInt()){
                        System.out.println("Invalid Input, please enter a valid number");
                        a.next();
                    }
                    g=a.nextInt();
                    if(g<1 || g>4){
                        System.out.println("Invalid number, please enter a valid number");
                        continue;
                    }
                    dice.set(dicenum,g);
                    break;
                }
                this.QA[b]-=1;
            }
            if(dicenum==6){
        while(true){
            int g=0;
        while(!a.hasNextInt()){
                        System.out.println("Invalid Input, please enter a valid number2");
                        a.next();
                    }
                    g=a.nextInt();
                    if(g<1 || g>6){
                        System.out.println("Invalid number, please enter a valid number");
                        continue;
                    }
                    dice.set(dicenum,g);
                    System.out.println("Would you like to use the selected Quality Assurance, or would you like to spend 3 demerits instead?");
                    System.out.println("Enter 1 to use the selected Quality Assurance, or 2 to spend demerits");
                    while(true){
                        String n=a.next();
                        if(n.compareTo("1")==0){
                            this.QA[b]-=1;
                            System.out.println("Quality Assurance has been used");
                            break;
                        }
                        else if(n.compareTo("2")==0){
                            if(this.demerits<0){
                            System.out.println("Error: not enough demerits, please use your quality point instead");
                            System.out.println("Enter 1 to use the selected Quality Assurance, or 2 to spend demerits");
                            continue;
                            }
                            System.out.println("Demerits were used");
                            this.demerits-=3;
                            break;
                        }
                        else{
                            System.out.println("Invalid Input");
                            continue;
                        }
                    }
                    break;
                }
            }
            //this.QA[b]-=1;

            System.out.println("Would you like to select different dice to change, or would you llke to quit? Enter c to choose a different die, or enter q to quit");
            //String n=a.next();
            while(true){
                String n=a.next();
            if(n.compareTo("c")==0){
                continue outerloop;
            }
            else if(n.compareTo("q")==0){
                break outerloop;
            }
            else{
                System.out.println("Invalid input");
                continue;
            }
        //break;

            }

    }
}

private String findtitle(int tra){
    /*if(tra<=2){

    }
    if(tra<=5){
        
    }
    if(tra<=8){
        
    }
    if(tra<=2){
        
    }
    if(tra<=2){
        
    }
    if(tra<=2){
        
    }
    if(tra<=2){
        
    }
    if(tra<=2){
        
    }
    if(tra<=2){
        
    }*/

    switch(tra%3){
        case 0:
            return titlelist[0];
        case 1:
            return titlelist[1];
        case 2:
            return titlelist[2];
        case 3:
            return titlelist[3];
        case 4:
            return titlelist[4];
        case 5:
            return titlelist[5];
        case 6:
            return titlelist[6];
        case 7:
            return titlelist[7];
        case 8:
            return titlelist[8];
        case 9:
            return titlelist[9];
        default:
            return "something has gone wrong";
    }

}

public void editcharacterinfo(){
    Scanner a=new Scanner(System.in);
    outerloop:
    while(true){
    System.out.println("Select a numbered option to edit, or press q to quit");
    System.out.printf("1. Change name\n2. Change demerits\n3. Change commendations\n4. Change tracks\n5. Change Quality Assurances\n6. Change description\n");
    while(true){
        String b=a.next();
        switch(b){
            case "1":
                editname();
                break;
            case "2":
                editdemerits();
                break;
            case "3":
                editcommendations();
                break;
            case "4":
                edittrack();
                break;
            case "5":
                editQA();
                break;
            case "6":
                editdescription();
                break;
            case "q":
                System.out.println("Quitting");
                break outerloop;
            default:
                System.out.println("Error: Invalid input");
                continue;
        }
        break;
    }
}
    /*
    What the user is allowed to edit

    name
    demerits
    commendations
    track
    QA but only by applying points into competency track
    description

    menu
        -change name
        -change demerits
            -function in place for this already
        =change commendations
        -change tracks
            -if changing track 1, user will be prompted to put points into QA
        -change description

    After this, the function will overwrite the corresponding character file
        -should prob save the file name as part of the object
    */
}
private void editname(){
    Scanner a=new Scanner(System.in);
    System.out.println("Enter new name");
    this.name=a.nextLine();
}

private void editdemerits(){
    Scanner a=new Scanner(System.in);
    while(true){
    System.out.println("Enter demerits");
    while(!(a.hasNextInt())){
        System.out.println("Invalid number");
        a.next();
    }
    int b=a.nextInt();
    if(b<0){
        System.out.println("Error: invalid number");
        //a.next();
        continue;
    }
    else{
    this.demerits=b;
    }
    break;
}
}

private void editcommendations(){
    Scanner a=new Scanner(System.in);
    while(true){
    System.out.println("Enter commendations");
    while(!(a.hasNextInt())){
        System.out.println("Invalid number");
        a.next();
    }
    int b=a.nextInt();
    if(b<0){
        System.out.println("Error: invalid number");
        continue;
    }
    else{
    this.commendations=b;
    }
    break;
}
}

private void edittrack(){
    Scanner a=new Scanner(System.in);
    System.out.println("Select which track you would like to edit, or enter q to quit");
    System.out.println("1. Competency\n2. Reality\n3. Anomaly");
    outerloop:
    while(true){
        String b=a.next();
        switch(b){
            case "1":
                System.out.printf("Current Competency value: %d\n", this.track[0]);
                System.out.println("Enter new value");
                while(!(a.hasNextInt())){
                    System.out.println("Error: Invalid input");
                    a.next();
                }
                int temp=a.nextInt();
                if(temp<0 || temp>30){
                    System.out.println("Error: invalid number");
                        System.out.println("Select which track you would like to edit, or enter q to quit");
    System.out.println("1. Competency\n2. Reality\n3. Anomaly");
                    continue outerloop;
                }
                this.track[0]=temp;
                break;
            case "2":
                System.out.printf("Current Reality value: %d\n", this.track[1]);
                System.out.println("Enter new value");
                while(!(a.hasNextInt())){
                    System.out.println("Error: Invalid input");
                    a.next();
                }
                int tempb=a.nextInt();
                if(tempb<0 || tempb>30){
                    System.out.println("Error: invalid number");
                        System.out.println("Select which track you would like to edit, or enter q to quit");
    System.out.println("1. Competency\n2. Reality\n3. Anomaly");
                    continue outerloop;
                }
                this.track[1]=tempb;
                break;
            case "3":
                System.out.printf("Current Anomaly value: %d\n", this.track[2]);
                System.out.println("Enter new value");
                while(!(a.hasNextInt())){
                    System.out.println("Error: Invalid input");
                    a.next();
                }
                int tempc=a.nextInt();
                if(tempc<0 || tempc>30){
                    System.out.println("Error: invalid number");
                        System.out.println("Select which track you would like to edit, or enter q to quit");
    System.out.println("1. Competency\n2. Reality\n3. Anomaly");
                    continue outerloop;
                }
                this.track[2]=tempc;
                break;
            case "q":
                System.out.println("Quitting");
                break outerloop;
            default:
                System.out.println("Error: Invalid input");
                continue;
        }
        break;
    }
}

private void editQA(){
    Scanner a=new Scanner(System.in);
    System.out.println("Select the Quality Assurance you would like to change");
    int qa=selectQA();
    if(qa<0){
        return;
    }
    System.out.printf("Current max value of this QA is %d\n",this.origQA[qa]);
    System.out.println("Enter the new value for this QA");
    while(true){
    while(!(a.hasNextInt())){
                    System.out.println("Error: Invalid input");
                    a.next();
                }
                int temp=a.nextInt();
                if(temp<0 || temp>9){
                    System.out.println("Error: Invalid number");
                    continue;
                }
                else{
    this.origQA[qa]=temp;
    this.QA[qa]=this.origQA[qa];
                }
                break;
            }
}

private void editdescription(){
    Scanner a=new Scanner(System.in);
    System.out.println("Enter new description");
    this.description=a.nextLine();
}

public void savechar(){
    try{
    Path path= Path.of("CS_Project/"+this.filename);
    Files.writeString(path,""+this.name+"\n");
    Files.writeString(path,""+this.commendations+"\n",StandardOpenOption.APPEND);
    Files.writeString(path,""+this.demerits+"\n",StandardOpenOption.APPEND);
    Files.writeString(path,""+this.track[0]+" "+this.track[1]+" "+this.track[2]+"\n",StandardOpenOption.APPEND);
    for(int i=0;i<this.origQA.length;i++){
        Files.writeString(path,this.origQA[i]+" ",StandardOpenOption.APPEND);
    }
    Files.writeString(path,"\n",StandardOpenOption.APPEND);
    Files.writeString(path,""+this.description,StandardOpenOption.APPEND);
    }
    catch (IOException e){
        System.err.println("Error saving Character");
    }


}


    /*
    To-Do:
    Build Constructors taking in path - done
    Method to roll dice - done
    Method to spend quality points/demerits to change dice - done
    Method to replenish spent QAs - done
    Method to Display Character Information - done
    Method to Edit Character Information - done
    Method to save to a file - done
    */
}
