package TextAdventure;

public class CrystalCase extends Item{
    private boolean openedCase;

    public CrystalCase(){
        super("CRYSTALCASE", false);
        openedCase = false;
    }

    @Override 
    public void open(){
        if (Game.findInventoryItem("CRYSTALCASE")!=null){
            if (openedCase == false){
                Game.print("Myra opens the small crystal case. Inside are four small crystals!");
                Game.addToInventory("BLUECRYSTAL");
                Game.addToInventory("GREENCRYSTAL");
                Game.addToInventory("BLACKCRYSTAL");
                Game.addToInventory("REDCRYSTAL");
                openedCase = true;
            }
            if (openedCase == true){
                Game.print("Myra already opened the crystal case!");
            }
        }
    }

}
