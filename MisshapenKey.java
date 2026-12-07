package TextAdventure;

public class MisshapenKey extends Item{
    
    protected boolean usedMissKey;
    
    public MisshapenKey(){
        super("MISSHAPENKEY", "The rusted, then broken key, now reforged! The shaft is a little uneven, " + //
                        "the bow a little warped. Shows character! It should still work just fine.", false);
        usedMissKey = false;
    }

    @Override 
    public void useItem(){
        if (Game.location.getName().equals("The Pit")){
            if (DragonBlessing.usedBless == true && usedMissKey == false){
                Game.print("Myra takes out the reforged, misshapen key. Oddly enough, thanks to its new imperfections the key fits perfectly into the keyhole in the door. Perhaps... No, it couldn't be. "+
                "Surely Myra would have heard that the Forlorn Dunes were home to the impossible art of Chronomancy. "+
                "How could such a thing have escaped notice since... Time immemorial? Although it would explain the candleflame and the briars and-- "+
                "\nNo, she needs to focus. She turns the Misshapen Key and the door begins to rise, taking with it the key once again. Though this time the key doesn't break, dissapearing into the doorway with the door."+
                "The way forward revealed, Myra can see the riches within.");
                Game.location.getExit(2).setIsLocked(false);//unlocks treasure stash beyond the pit.
                Game.print("Myra hears falling sand behind her, and a quick glance reveals the path across the pit fading away as the blessing receeds.");
                DragonBlessing.usedBless = false;
                Game.inventory.remove(Game.findInventoryItem("MISSHAPENKEY"));
            }
            else if(DragonBlessing.usedBless == true && usedMissKey == true){
                Game.print("Myra already opened the door!");
            }
            else if(DragonBlessing.usedBless == false){
                Game.print("As much as Myra would love to be able to reach across the pit, her arms simply aren't long enough. Even if she could convince Sigurd to try and throw her across the pit, she'd have no way of getting back. Very inconvenient.");
            }
        }
    }
}
