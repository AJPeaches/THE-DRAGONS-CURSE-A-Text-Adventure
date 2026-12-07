package TextAdventure;

public class FadedPrayerbook extends Item {

    private boolean usedBook;

    public FadedPrayerbook(){
        super("FADEDPRAYERBOOK", "Ink long faded with age, only a singular passage remains legible:\n" + //
                        "In Darkest Depth, \n" + //
                        "In Deepest Night,\n" + //
                        "I am the child of Humanity's greatest gift.\n" + //
                        "I am the bounty of the oasis.\n" + //
                        "I am ----\n" + //
                        "The last word is a black smudge of ink. Water damage, from the look of it. ", false);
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
