package TextAdventure;

public class RedCrystal extends Item {
    
    private boolean usedCrystal;

    public RedCrystal(){
        super("REDCRYSTAL", "Delicate red crystal faceted into a narrow diamond. " + //
                        "Light catches oddly within its core, giving the illusion of a burning flame.", false);
        usedCrystal = false;
    }

    @Override 
    public void useItem(){
        if (Game.location.getName().equals("Strange Room")){
            if (Game.location.getExit(3).checkIsLocked() == true)
                if (usedCrystal == false){
                    Game.print("Myra slides the red crystal into the hole in the door. ... Nothing happens!");
                    usedCrystal = true;
                }
                else if (usedCrystal == true){
                    Game.print("Myra already tried the red crystal!");
                }
        }
    }
    
}
