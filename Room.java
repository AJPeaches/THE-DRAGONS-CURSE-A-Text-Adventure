package TextAdventure;

import java.util.HashMap;

import Labs.RoomTest;

public class Room { //define room class variables
    private String name;//room name
    private Room directions [];//Directions array 
    private boolean isLocked;
    public static HashMap <String, String> RoomMap = new HashMap<>();
    public static HashMap <String, Room> WorldExplored = new HashMap<>();
    

    public Room (String n) {
    name = n;
    directions = new Room [6];
    WorldExplored.put(n, this);
    isLocked = false;
    }

    public String getName(){
        return name;
    }

    public String getDesc(){
        return RoomMap.get(name);
    }

    public void setName(String whatName){
        name = whatName;
    }

    public Room getExit (int dir){
        return directions[dir];
    }

    public void addExit(Room destination, int dir){//dir = direction, destination is room gone to with direction
        directions [dir] = destination;//destination = directions [direction from index]
    }

    public boolean checkIsLocked(){
        return isLocked;
    }
    
    public void setIsLocked(boolean lock){
        isLocked = lock;
    }

    public Item getItem(String itemName){
        return Item.ItemList.get(itemName);
    }

    public void addItem(String name, Item i){//i = item
        Item.ItemList.put(name, i);
    }

    public boolean hasItem(String name){//just checks if hasItem status
        return Item.ItemList.containsKey(name);
    }

    public void removeItem(String name){
        Item.ItemList.remove(name);
    }

    public String toString(){
        return name +"\n"+ getDesc(); //Add line break between name and description later if possible
    }
}
