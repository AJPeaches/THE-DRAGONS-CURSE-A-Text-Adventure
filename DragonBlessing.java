package TextAdventure;

public class DragonBlessing extends Item{

    protected static boolean usedBless;

    public DragonBlessing(){
        super("DRAGONSBLESSING", "Ephemeral, formless magic entrusted to the Dragon-Hearted by the Chained Dragon. " + //
                        "Bends to the needs of its holder, and makes the air smell faintly of lotus. ", false);
        usedBless = false;
    }

    @Override
    public void useItem(){
        if(Game.location.getName().equals("The Pit")){
            if (Game.location.getExit(2).checkIsLocked() == true){
                Game.print("Calling upon the blessing of the Chained Dragon, Myra steps off the ledge above the pit... "+
                "And beneath her feet rise piles of sand--as if watching the grains fall in reverse they return to their place from aeons ago. "+
                "She crosses the pit harmlessly, and comes to the other side. Haltingly, her friends follow in her footsteps. Then she looks at the door. "+
                "It's locked, and the keyhole looks as though its been melted...");
                usedBless = true;
            }
        }
    }
}
