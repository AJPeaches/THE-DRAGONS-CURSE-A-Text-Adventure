package TextAdventure;

public class TarnishedKey extends Item {
    public TarnishedKey(String n, boolean weight){
        super(n, weight);
    }

    @Override
    public void useItem(){
        if (Game.inventory.contains(this)){
            Game.print("You use the Tarnished Key to unlock the door to the treasure room!");
            Room treasureRoom = Room.WorldExplored.get("The Treasure Room");
            treasureRoom.setIsLocked(false);
        }
        else{
            Game.print("You don't have the Tarnished Key in your inventory!");
        }
    }
}