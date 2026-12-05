package TextAdventure;

import java.util.HashMap;

public class Item {
    // Contains String as Key, Item as what's in map
     //variables
    private String itemName;
    private String itemDesc;
    private boolean isHeavy = true;
    public static HashMap <String, Item> ItemList = new HashMap<>();//name, item oject. All items.
    public static HashMap <String, String> ItemMap = new HashMap<>();//name, desc
    //constructor 
    public Item(String n, boolean weight){
        itemName = n;
        isHeavy = weight;
        ItemList.put(n, this);//adds to item masterlist
        itemDesc = "";
    }

    public String getItemName(){
        return itemName;
    }

    public void setItemName(String whatName){
        itemName = whatName;
    }

    public String getItemDesc(){
        return itemDesc = ItemMap.get(itemName);
    }

    //Super Methods
    public void useItem(){
        Game.print("Myra cannot use "+itemName+"here!");
    }

    public void open(){//For: Crystal Case
        Game.print("Myra cannot open "+itemName+"!");
    }

    public void look(){
        Game.print(getItemDesc());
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
        itemDesc = getItemDesc();
        return itemName + "\n" + itemDesc;
    }
}
