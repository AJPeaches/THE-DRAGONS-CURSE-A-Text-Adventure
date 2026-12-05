package TextAdventure;

public class CrystalCase extends Item{
    private boolean openedCase;

    public CrystalCase(){
        super("CRYSTALCASE", false);
        openedCase = false;
    }

    @Override 
    public void open(){
        if (openedCase == false){
            Game.print("Myra opens the small crystal case. Inside are four small crystals!");
            Game.inventory.add(new BlueCrystal());
            Game.inventory.add(new GreenCrystal());
            Game.inventory.add(new BlackCrystal());
            Game.inventory.add(new RedCrystal());
            openedCase = true;
        }
        else if (openedCase == true){
            Game.print("Myra already opened the crystal case!");
        }
    }

}
