package TextAdventure;

import java.util.Scanner;

import Labs.ItemTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;


public class Game {
    public static String error = "ERROR";
    protected static Room location = World.buildWorld();
    protected static ArrayList <Item> inventory = new ArrayList<Item>();//player inventory list
    protected static ArrayList <String> inputLog = new ArrayList<>();
    protected static GameGUI gui;
    
    static Scanner input = new Scanner(System.in);

    //Main: runs game
    public static void main(String[] args){
        addRoomDesc();
        //addItemDesc();
        gui = new GameGUI();
        gui.createGUI();
        print("");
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
                        line = "";
                        while (!line.equals("#")){
                            desc += line;
                            line = roomReader.nextLine();
                        }
                        Room.RoomMap.put(name, desc);
                    }
                    roomReader.close();
                }
                catch(Exception exeception){
                    Game.print(error);
                    exeception.printStackTrace();
                }
            }
    }

    public static void addItemDesc(){
            File ItemDesc = new File("ItemDescriptions.txt");
            if (ItemDesc.exists()){
                try {
                    String name = "";//item name
                    String desc = "";//item desc
                    String line = "";//current line, there to prevent skipping lines
                    Scanner itemReader = new Scanner(ItemDesc);
                    while (itemReader.hasNextLine()){
                        name = itemReader.nextLine();
                        desc = "";
                        line = "";
                        while (!line.equals("#")){
                            desc += line;
                            line = itemReader.nextLine();
                        }
                        Room.RoomMap.put(name, desc);
                    }
                    itemReader.close();
                }
                catch(Exception exeception){
                    Game.print(error);
                    exeception.printStackTrace();
                }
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
            File saveFile = new File("save0.sav");
            try {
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

    //Game print instead of system.out.println("stuff");
    public static void print(Object obj){
        gui.updateGameText(obj.toString());
    }
    //Input Log is list of game reactions ie you move north, you pick up a key
    public static String getInputLog(){
        String inputString = "";
        for (String s : inputLog){
                inputString += s + "\n";
            }
            return inputString;
    }
    //Location retriever for other classes
    public static Room getLocation(){
        return location;
    }

    //Take Item
    public static void takeItem(String name){
        name = name.strip();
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
            Game.print("There is no "+name+" to take!");
            inputLog.add("There is no "+name+" to take!");
        }
    }

    public static String getInventory(){
        String inv = "Inventory: ";
            if (inventory.size() == 0){
                inv += "Empty";
            }
            else {
                for (int i = 0; i < inventory.size(); i++){
                    inv += inventory.get(i).getItemName();//get name per index, so names in order of pick up
                    if (i != inventory.size()-1){
                        inv += ", ";
                    }
                }
            }
            return inv;
    }

    public static void addToInventory(String name){
        Item i = Item.getItem(name);
        inventory.add(i);
    }

    public static void removeFromInventory(String name){
        Item i = Item.getItem(name);
        inventory.remove(i);
    }

    public static Item findInventoryItem(String itemName){
        Item item = null;
        for (Item i : inventory){
            if (i.getItemName().equals(itemName))
                item = i;
        }
        return item;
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
                inputLog.add("Please input a valid direction!");
                return;
        }
        //End Switch case
        if (location.getExit(way) != null){
            if (location.getExit(way).checkIsLocked() == true){
                Game.print("The door is locked!");
                inputLog.add("The door is locked!");
                return;
            }
            else {
                Game.print("Myra moves "+ d.toLowerCase()+".");
                inputLog.add("Myra moves "+ d.toLowerCase()+".");
                    }
                }
            else {
                Game.print("Myra cannot go that way!");
                inputLog.add("Myra cannot go "+d+"!");
                return;
            }
                location = location.getExit(way);
                Game.print("");
    }  

    //Run game method
    public static void runGame(String c){
        String [] fullCommand;
        fullCommand = c
            .toUpperCase()
            .replaceAll("\\b(THE|TO\\", " ")
            .split(" ");
        String command = fullCommand[0];
        String itemName;
            switch(command){
                case "GO":
                    if (fullCommand.length < 2){
                        Game.print("Please input a direction to move.");
                        inputLog.add("Please input a direction to move.");
                    }
                    else     
                        move(fullCommand [1]);
                    break;

                case "EAST", "WEST", "NORTH", "SOUTH", "UP", "DOWN":
                    move(command);
                    break;

                case "TAKE", "GRAB":
                    if (fullCommand.length < 2){
                            Game.print("Please input an item to take.");
                            break;
                        }
                    itemName = "";
                    for (int i = 1; i < fullCommand.length; i++){
                        itemName += fullCommand[i];
                    }
                    takeItem(itemName);
                    break;

                case "USE":
                    if (fullCommand.length < 2){
                            Game.print("Please input an item to use.");
                            break;
                        }
                        if (inventory.size() != 0){//if inventory isn't empty 
                            for (int i = 0; i < inventory.size(); i++){
                                if (inventory.get(i).getItemName().equals(fullCommand[1])){//if item name is same as inputted
                                    inventory.get(i).useItem();//use item
                                    break;
                                }
                            }
                            break;
                        }
                        else
                        {
                            Game.print("You don't have "+fullCommand[1]+" in your inventory!");
                        }
                        break;
                case "OPEN":
                    if (fullCommand.length < 2){
                            Game.print("Please input something to open.");
                            break;
                        }
                    else if (findInventoryItem(fullCommand[1])!=null){//if inventory contains string name
                            ItemTest.getItem(fullCommand[1]).open();
                        }
                        else if (location.hasItem(fullCommand[1])){
                            location.getItem(fullCommand[1]).open();
                        }
                        break;
                case "SAVE":
                    saveGame();
                    Game.print("Game saved!");
                    inputLog.add("Game Saved!");
                    break;
                case "LOAD":
                    loadGame();
                    Game.print("Game loaded!");
                    inputLog.add("Game Loaded!");
                    break;
                case "EXIT":
                    Game.print("Farewell, see you next time!");
                    break;
                default:
                    Game.print("What should Myra do?: ");
                    Game.print("HINT: ");
                    break;
            }
        }
    }//End game