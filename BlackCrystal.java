package TextAdventure;

public class BlackCrystal extends Item{
    
    private boolean usedCrystal;
    
    public BlackCrystal(){
        super("BLACKCRYSTAL", false);
        usedCrystal = false;
    }

    @Override 
    public void useItem(){
        if (Game.location.getName().equals("Strange Room")){
            if (Game.location.getExit(3).checkIsLocked() == true)
                if (usedCrystal == false){
                    Game.print("Myra slides the black crystal into the hole in the door. ... Nothing happens!");
                    usedCrystal = true;
                }
                else if (usedCrystal == true){
                    Game.print("Myra already tried the black crystal!");
                }
        }
    }
}
