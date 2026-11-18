package TextAdventure;

import java.util.HashMap;

public class Item {
    public static HashMap <String, Item> ItemList = new HashMap<>();// Contains String as Key, Item as what's in map
     //variables
    private String itemName;
    //private String itemDesc;
    private boolean isHeavy = true;
    //constructor 
    public Item(String n, boolean weight){
        itemName = n;
        isHeavy = weight;
    }

    public String getItemName(){
        return itemName;
    }

    public void setItemName(String whatName){
        itemName = whatName;
    }

    public static Item getItem(String name){
        return ItemList.get(name);
    }
    //Super Methods
    public void useItem(){
        Game.print("Myra cannot use this item here!");
    }

    public void open(){//For: Crystal Case
        Game.print("Myra cannot open that!");
    }

    public void addToInventory(Item i){
        Game.inventory.add(i);
    }

    public void removeFromInventory(Item i){
        Game.inventory.remove(i);
    }
    //To pick up or not to pick up, this is the variable that decides
    public boolean isHeavy(){
        return isHeavy;
    }

    public void setWeight(boolean weight){
        isHeavy = weight;
    }
    //Item to String: Item Name - TODO addItemDesc
    public String toString(){
        return itemName; //+ "/n" + item desc
    }
}
