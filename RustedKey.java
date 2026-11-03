package TextAdventure;

public class RustedKey extends Item {
    public RustedKey(String n, boolean weight){
        super(n, weight);
    }

    @Override
    public void useItem(){
        Game.print("You use the Rusted Key to unlock the door to pit!");
        Room pit = Room.WorldExplored.get("The Pit");
        pit.setIsLocked(false);
    }
    
}
