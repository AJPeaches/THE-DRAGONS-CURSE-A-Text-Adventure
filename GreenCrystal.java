package TextAdventure;

public class GreenCrystal extends Item{

    private boolean usedCrystal;

    public GreenCrystal(){
        super("GREENCRYSTAL", "Delicate green crystal faceted into a narrow diamond. " + //
                        "Within its depths the shape of a leaf is faintly visible. ", false);
        usedCrystal = false;
    }

    @Override 
    public void useItem(){
        if (Game.location.getName().equals("Strange Room")){
            if (Game.location.getExit(3).checkIsLocked() == true)
                if (usedCrystal == false){
                    Game.print("Myra slides the green crystal into the hole in the door. ... Nothing happens!");
                    usedCrystal = true;
                }
                else if (usedCrystal == true){
                    Game.print("Myra already tried the green crystal!");
                }
        }
    }


}
