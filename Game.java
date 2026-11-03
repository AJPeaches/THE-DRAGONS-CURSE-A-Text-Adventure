package TextAdventure;

import java.util.Scanner;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;


public class Game {
    public static String error = "ERROR";
    private static Room location = World.buildWorld();
    private static ArrayList <Item> inventory = new ArrayList<Item>();//player inventory list
    
    static Scanner input = new Scanner(System.in);

    //Main: runs game
    public static void main(String[] args){
        runGame();
    }

    public static void addRoomDesc(){
            File RoomDescriptions = new File("RoomDescriptions.txt");
            if (RoomDescriptions.exists()){
                try {
                    String name = "";//room name
                    String desc = "";//room desc
                    String line = "";//current line, there to prevent skipping lines
                    Scanner roomReader = new Scanner(RoomDescriptions);
                    while (roomReader.hasNextLine()){
                        name = roomReader.nextLine();
                        desc = "";
                        while (!line.equals("#")){
                            desc += line;
                            line = roomReader.nextLine();
                        }
                        Room.RoomMap.put(name, desc);
                    }
                    roomReader.close();
                }
                catch(FileNotFoundException exeception){
                    Game.print(error);
                    exeception.printStackTrace();
                }
            }
        }

    //Game print instead of system.out.println("stuff");
    public static void print(Object obj){
        System.out.println(obj);
    }

    //Take Item
    public static void takeItem(String name){
        if (location.hasItem(name) == true){//Checks if location has item with inputted name
            if (location.getItem(name).isHeavy() == false){
                inventory.add(location.getItem(name));
                Game.print("Myra takes the "+location.getItem(name)+"!");//
                location.removeItem(name);
            }
            else if (location.getItem(name).isHeavy() == true){
                Game.print("Myra cannot lift the "+location.getItem(name)+"!");
            }
        }
        else {
            Game.print("There is nothing by that name to take!");
        }
    }

    public static void saveGame(){
            try {
                File saveFile = new File("save0.sav");
                saveFile.createNewFile();
                ObjectOutputStream outStream = new ObjectOutputStream(new FileOutputStream(saveFile));
                outStream.writeObject(location);
                outStream.writeObject(inventory);
                outStream.writeObject(Room.WorldExplored);
                outStream.close();
            }
            catch(IOException execept){
                print(error);
                execept.printStackTrace();
            }
        }

        @SuppressWarnings("unchecked")
        public static void loadGame(){
            try {
                File saveFile = new File("save0.sav");
                ObjectInputStream inStream = new ObjectInputStream(new FileInputStream(saveFile));
                location = (Room) inStream.readObject();
                inventory = (ArrayList <Item>) inStream.readObject();
                Room.WorldExplored = (HashMap <String, Room>) inStream.readObject();
                inStream.close();
            }
            catch(Exception exeception){
                print(error);
                exeception.printStackTrace();
            }
        }

    //move method
    public static void move(String d){//d = direction
        int way = -1; //placeholder array int
        switch(d.toUpperCase()){
            case "EAST":
                way = 0;
                break;//Ends case statement at correct case, increases run speed.
            case "WEST":
                way = 1;
                break;
            case "NORTH":
                way = 2;
                break;
            case "SOUTH":
                way = 3;
                break;
            case "UP":
                way = 4;
                break;
            case "DOWN":
                way = 5;
                break;
            default:
                Game.print("Please input a valid direction.");
                return;
        }
        //End Switch case
        if (location.getExit(way) != null){
            if (location.checkIsLocked() == false){
                location = location.getExit(way);
                Game.print(location);
            }
            else {
                Game.print("The door is locked! You cannot go that way!");
            }
        } 
        else {
            Game.print("You cannot go that way!");
        }
    }  

    //Run game method
    public static void runGame(){
        String choice = "n/a";
        Game.print("Text Adventure intro");
        Game.print(location);
        Game.print("What should Myra do?: ");
        Game.print("HINT: Type 'I' to open inventory");
        while (choice != "EXIT"){
            Game.print("Command:");
            choice = input.nextLine().toUpperCase();
            String [] splitChoice = choice.split(" ");
            
            switch(splitChoice [0]){
                case "GO":
                    move(splitChoice [1]);
                    break;
                case "EAST":
                    move("EAST");
                    break;
                case "WEST":
                    move("WEST");
                    break;
                case "NORTH":
                    move("NORTH");
                    break;
                case "SOUTH":
                    move("SOUTH");
                    break;
                case "UP":
                    move("UP");
                    break;
                case "DOWN":
                    move("DOWN");
                    break;//end movement
                case "I": //Inventory open
                    Game.print(inventory);
                    break;
                case "TAKE"://take item
                    takeItem(splitChoice [1]);
                    break;
                case "SAVE":
                    saveGame();
                    Game.print("Game saved!");
                    break;
                case "LOAD":
                    loadGame();
                    Game.print("Game loaded!");
                    break;
                case "EXIT":
                    Game.print("Farewell, see you next time!");
                    break;
                default:
                    Game.print(location);
                    Game.print("What should Myra do?: ");
                    Game.print("HINT: Type 'I' to open inventory");
                    break;
            }//End input switch case
        }//End while loop
    }//End run game
}//end game class