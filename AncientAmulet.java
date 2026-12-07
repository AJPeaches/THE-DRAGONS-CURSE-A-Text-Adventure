package TextAdventure;

public class AncientAmulet extends Item{

    protected static boolean usedAmulet;//allows for faded prayed to be used
    
    public AncientAmulet(){
        super("ANCIENTAMULET", "Once clutched by a long entombed priestess of the Old Order. " + //
            "Its central gem is faded and cracked, but seems to have brilliant in the time of the priestess.", false);
        usedAmulet = false;
    }

    @Override 
    public void useItem(){
        if (Game.location.getName().equals("Dragon's Chamber")){
            if (usedAmulet == true){
                Game.print("Myra already used the Ancient Amulet!");
            }
            else if (usedAmulet == false){
                Game.print("Hiding behind Falkor, Myra pulls the Ancient Amulet out of the folds of her dress. Then, with a nod to Falkor, steps out into the view of the Dragon. Its twin heads focus onto her, roars falling silent as its eyes focus on the amulet.");
                usedAmulet = true;
            }
        }
    }

}
