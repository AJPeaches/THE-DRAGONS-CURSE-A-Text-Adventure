package TextAdventure;

public class TarnishedKey extends Item {
    private boolean usedTarnKey;
    public TarnishedKey(){
        super("TARNISHEDKEY", "Silvery key, aged. The bow is hewn into rolling waves, or perhaps dunes.", false);
        usedTarnKey = false;
    }

    @Override
    public void useItem(){
        if (Game.location.getName().equals("Decorated Hall")){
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
        }
        else {
            Game.print("Myra can't use the Tarnished Key here!");
        }
    }
}