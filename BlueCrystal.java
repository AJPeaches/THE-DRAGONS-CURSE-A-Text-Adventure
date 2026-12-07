package TextAdventure;

public class BlueCrystal extends Item{
    private boolean usedCrystal;

    public BlueCrystal(){
        super("BLUECRYSTAL", "Delicate deep blue crystal faceted into a narrow diamond. " + //
                        "Turned in the hand it’s hue is reminiscent more of a distant sea, waves churning just below the surface. ", false);
        usedCrystal = false;
    }

    @Override 
    public void useItem(){
        if (Game.location.getName().equals("Strange Room")){
            if (Game.location.getExit(3).checkIsLocked() == true)
                if (usedCrystal == false){
                    Game.print("Myra slides the blue crystal into the hole in the door. ... A click, then the door grinds open, revealing the once-sealed chamber.");
                    Game.location.getExit(3).setIsLocked(false);
                    Game.removeFromInventory("BLUECRYSTAL");
                    usedCrystal = true;
                }
        }
    }
}
