package TextAdventure;

public class TarnishedKey extends Item {
    private boolean usedTarnKey;
    public TarnishedKey(){
        super("TARNISHEDKEY", false);
        usedTarnKey = false;
    }

    @Override
    public void useItem(){
        if (Game.location.getName().equals("Decorated Hall"))
            if (Game.location.getExit(2).checkIsLocked() == true){
                if (usedTarnKey == false){
                    Game.print("Myra slides the Tarnished Key into the wooden door's lock. It clicks, and the door creaks open. She puts the key back in her pocket.");
                    Game.location.getExit(2).setIsLocked(false);
                    usedTarnKey = true;
                }
                else {
                    Game.print("Myra already used the Tarnished Key!");
                }

            }
            if (Game.inventory.contains(this)){
                Game.print("You use the Tarnished Key to unlock the door to the treasure room!");
                Room treasureRoom = Room.WorldExplored.get("The Treasure Room");
                treasureRoom.setIsLocked(false);
                usedTarnKey = true;
            }
            else{
                Game.print("You don't have the Tarnished Key in your inventory!");
        }
    }
}