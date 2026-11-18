package TextAdventure;

public class DragonBlessing extends Item{
    public DragonBlessing(){
        super("DRAGONSBLESSING", false);
    }

    @Override
    public void useItem(){
        if(Game.location.getName().equals("The Pit")){
            if (Game.location.getExit(2).checkIsLocked() == true){
                Game.print("Calling upon the blessing of the Chained Dragon, Myra steps off the ledge above the pit... And walks on air. She crosses the pit harmlessly, and comes to the other side. Haltingly, her friends follow in her footsteps. Then she looks at the door. It's locked, and the keyhole looks as though its been melted...");
                //TODO: Locked door in locked door? Door that requires 2 keys.
            }
        }
    }
}
