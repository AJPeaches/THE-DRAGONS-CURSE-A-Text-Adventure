package TextAdventure;

import java.io.Serializable;
import java.util.HashMap;

public class Room implements Serializable{ //define room class variables
    private String name;//room name
    private Room directions [];//Directions array 
    private boolean isLocked;
    public static HashMap <String, String> RoomMap = new HashMap<>();
    public static HashMap <String, Room> WorldExplored = new HashMap<>();
    public static HashMap <String, Item> RoomItemList = new HashMap<>();
    public static HashMap <String, NPC> NPCList = new HashMap<>();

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
    public void setRoomDesc(String roomName, String whatdesc){
        RoomMap.replace(roomName, whatdesc);//replaces/updates room desc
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

    public static Item getRoomItem(String itemName){
        return RoomItemList.get(itemName);
    }

    public void addItem(String name, Item i){//i = item
        RoomItemList.put(name, i);
    }

    public boolean hasItem(String name){//just checks if item exists?
        return RoomItemList.containsKey(name);
    }

    public void removeItem(String name){//deletes item from room and item list
        RoomItemList.remove(name);
    }

    public void addNPC(String name, NPC npc){
        NPCList.put(name, npc);
    }

    public NPC getNPC(String n){
        return NPCList.get(n);
    }
    
    public NPC removeNPC(String name){
        return NPCList.remove(name);
    }

    public String toString(){
        return name +"\n" + getDesc(); //Add line break between name and description later if possible
    }
}
