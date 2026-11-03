package TextAdventure;

import Labs.GameTest;

public class Item {
     //variables
    private String itemName;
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

    public void useItem(){
        Game.print("You cannot use this item here!");
    }

    public boolean isHeavy(){
        return isHeavy;
    }

    public void setWeight(boolean weight){
        isHeavy = weight;
    }

    public String toString(){
        return itemName+" - ";
    }
}
