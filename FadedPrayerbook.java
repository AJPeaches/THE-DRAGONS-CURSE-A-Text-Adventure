package TextAdventure;

public class FadedPrayerbook extends Item {

    private boolean usedBook;

    public FadedPrayerbook(){
        super("FADEDPRAYERBOOK", false);
        usedBook = false;
    }

    @Override 
    public void useItem(){
        if (Game.location.getName().equals("Dragon's Chamber")){
            if (AncientAmulet.usedAmulet == true && usedBook == false){
                Game.print("Myra reads out the incomplete prayer to the Chained Dragon... its rampaging head falters, and awaits the conclusion of the prayer!");
                usedBook = true;
                ChainedDragon.canTalkDragon = true;
            }
        }
    }
}
