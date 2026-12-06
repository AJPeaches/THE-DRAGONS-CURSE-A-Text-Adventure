package TextAdventure;

import java.util.Scanner;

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
    public static String intro = "MYRA, a priestess of the Old Gods and a talented healer, has come far from home. Her journey started in her home, the Old Wood, where she grew up alongside " + //
                "SIGURD. SIGURD, a wood carver and barbaric fighter, whose mother fled from the Lowlands of Shadow with her baby, came to know MYRA as a younger sister of sorts. Things were " + //
                "peaceful for a time. Until the Curse began to spread. One morning, after a forboding dream, MYRA and SIGURD made the trip to the Dragon of the Forest--and learned of the horrible truth: " + //
                "The Dragons are dying. But HOPE is not lost! Not yet! For the DRAGON-HEARTED can be found, and it is they who can repell the forces of the Dragons' Curse, they who can scorch the seeds of " + //
                "division and strife, they who can show the world that hate can never triumph over HOPE! \n" + //
                "And so, MYRA and SIGURD struck out in search of the legendary DRAGON-HEARTED: The Whisperer, Reflection of Order; The Guardian, Right Hand of Night; The Blood Mage, Ember of Revolution; " + //
                "The Knight, Thunder of Justice; The Ronin, Seaswept Warrior of the East; and The Drifter, Wanderer of the Barrens. \n" + //
                "On their journey to find the DRAGON-HEARTED, MYRA and SIGURD found friends in ANARKAN, leader of the Fiery Peaks and a skilled mage; in FALKOR, knight of the fallen Princess Bryndis; in TATSUYA, a samurai of the distant Isle of Eternal Blossom; \n" + //
                "and, after a brief duel, in GRIMR, a skilled--but reformed--thief and hunter. Together, the six have done their best to fill in for the still-absent DRAGON-HEARTED as they continue their search. \n" + //
                "It is this search that brings the party to the Pyramid, following multiple encounters with the sowers of the Curse and an inadvertent hint from the one they call THE ORIGIN.";
    protected static Room location = World.buildWorld();
    protected static ArrayList <Item> inventory = new ArrayList<Item>();//player inventory list
    protected static GameGUI gui;
    public static boolean canWin = false;
    public static boolean ending2 = false;
    
    static Scanner input = new Scanner(System.in);

    //Main: runs game
    public static void main(String[] args){
        addRoomDesc();
        addItemDesc();
        gui = new GameGUI();
        gui.createGUI();
        print(intro);
    }

    public static void addRoomDesc(){
        File RoomDesc = new File("RoomDesc.txt");
        if (RoomDesc.exists()){
            try {
                String name = "";//room name
                String desc = "";//room desc
                String line = "";//current line, there to prevent skipping lines
                Scanner roomReader = new Scanner(RoomDesc);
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
            File ItemDesc = new File("ItemDesc.txt");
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
                        Item.ItemMap.put(name, desc);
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
    //Location retriever for other classes
    public static Room getLocation(){
        return location;
    }

    //Item methods
    @SuppressWarnings("static-access")
    public static void takeItem(String name){
        name = name.strip();
        if (location.hasItem(name) == true){//Checks if location has item with inputted name
            if (location.getRoomItem(name).isHeavy() == false){
                addToInventory(name);
                Game.print("Myra takes the "+name+"!");//
                location.removeItem(name);
            }
            else if (location.getRoomItem(name).isHeavy() == true){
                Game.print("Myra cannot lift the "+name+"!");
            }
        }
        else {
            Game.print("There is no "+name+" to take!");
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
        Item i = getItem(name);
        inventory.add(i);
    }

    public static void removeFromInventory(String name){
        Item i = getItem(name);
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

    @SuppressWarnings("static-access")
    public static Item getItem(String name){
        Item i = null;
        if (findInventoryItem(name) != null){
            i = findInventoryItem(name);
        }
        else if(location.hasItem(name) == true){
            i = location.getRoomItem(name);
        }
        return i;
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
            if (location.getExit(way).checkIsLocked() == true){
                Game.print("The door is locked!");
                return;
            }
            else {
                Game.print("Myra moves "+ d.toLowerCase()+".");
                
                    }
                }
            else {
                Game.print("Myra cannot go that way!");
                return;
            }
                location = location.getExit(way);
                Game.print("");
    }  

    //Run game method
    @SuppressWarnings("static-access")
    public static void runGame(String c){
        World.Ending();
        String [] fullCommand;
        fullCommand = c
            .toUpperCase()
            .replaceAll("\\b(THE|TO)\\b", " ")
            .split(" ");
        String command = fullCommand[0];
        String itemName;
            switch(command){
                case "GO":
                    if (fullCommand.length < 2){
                        Game.print("Please input a direction to move.");
                    }
                    else     
                        move(fullCommand [1]);
                    break;
                case "EAST", "WEST", "NORTH", "SOUTH", "UP", "DOWN":
                    move(command);
                    break;
                case "TAKE":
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
                case "LOOK":
                    if (fullCommand.length < 2){
                        Game.print("Please input something to look at.");
                        break;
                    }
                    else if (location.hasItem(fullCommand[1])){
                        location.getRoomItem(fullCommand[1]).look();
                    }
                    else {
                        Game.print("Myra looks at "+fullCommand[1]+" but doesn't see anything of note.");
                    }
                    break;
                case "OPEN":
                    if (fullCommand.length < 2){
                        Game.print("Please input something to open.");
                    break;
                    }
                    else if (findInventoryItem(fullCommand[1]) != null){//if inventory contains string name
                        findInventoryItem(fullCommand[1]).open();
                    }
                    else if (location.hasItem(fullCommand[1])){
                        location.getRoomItem(fullCommand[1]).open();
                    }
                    break;
                case "TALK":
                    if(location.getNPC(fullCommand[1]) != null){
                        location.getNPC(fullCommand[1]).talk();
                    }
                    break;
                case "GIVE":
                    if (location.getNPC(fullCommand[1]) != null){
                        if(findInventoryItem(fullCommand[2]) != null){
                            location.getNPC(fullCommand[1]).give(findInventoryItem(fullCommand[2]));
                        }
                        else{
                            Game.print("Myra doesn't have "+fullCommand[2]+"!");
                        }
                    }
                    else {
                        Game.print(fullCommand[1]+" isn't in this room!");
                    }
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
                    Game.print("What should Myra do?: ");
                    Game.print("HINT: ");
                    break;
            }
        }
    }//End game