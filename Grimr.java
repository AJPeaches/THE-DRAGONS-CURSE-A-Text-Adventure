package TextAdventure;

public class Grimr extends NPC{

    public boolean giftedHorse;
    protected  int convoNumber;

    public Grimr(){
        super("GRIMR");
        giftedHorse=false;
        convoNumber = 0;
    }

    @Override 
    public void talk(){
        switch (convoNumber) {
            case 0:
                convo0();
                break;
            case 1:
                convo1();
        }
    }

    @Override 
    public void give(Item i){
        if (i.getItemName().equals("CARVEDHORSE")){
            Game.print("Grimr watches Myra's hands, trying to puzzle together what she hides in her palms. At her gesture they extend a palm. "+
            "Their eye widens as they register the Carved Horse. They run their fingers over the softened edges of the horse, index brushing the geometric mane.");
            say("Where did you...? No, I'm sorry. Thank you. You've no idea what this means to me.");
            Game.print("Myra wants to know more, but they feel bad enough having pushed so hard earlier.");
        }
    }

    public int convo0(){//hidden tomb convo
        if(Game.location.getName().equals("Hidden Tomb") && Sarcophagus.lookedAtSarc == true){//need to look at sarcophagus first
            Game.print("Grimr doesn't even look at her, but their hands lower to their sides.");
            say("...You wish to ask me something, do you not?");
            String[] responses = {
                "Who is this?"
            };
            int option = getResponse(responses);
            switch(option){
                case 1:
                    Game.print("Grimr's brow twitches, their eye flicking over to look at her. A grimace, Myra realizes.");
                    say("That obvious, huh?");
                    Game.print("They sigh.");
                    say("And I suspect you will not be letting it go?");
                    Game.print("Myra shakes her head.");
                    say("...An old friend. I don't make promises anymore. Hers was one of my last.");
                    Game.print("Then Grimr begins to slide open the Sarcophagus. Myra jumps at the grumbling of stone on stone.");
                    say("You remind me of her, just a bit. She actually had freckles, just like yours. You have the same laugh. You... ");
                    Game.print("The Sarcophagus lies open. Clutched in the nearly skeletal remains of the woman--wrapped tight in white linen strips--clutching an mirror-like amulet.");
                    say("She was a priestess, too. One of the first of your Order. Our Order.");
                    Game.print("The promise?");
                    say("'Finish it.'");
                    Game.print("No matter how Myra thinks to ask, she cannot pry any further.");
                    say("...If what I think still lies at the bottom of this place, you'll need this.");
                    Game.print("Grimr, tenderly, unwraps the priestess's fingers from the amulet. Then they hand it to her.");
                    Game.inventory.add(new AncientAmulet());
                    Game.location.setRoomDesc("Hidden Tomb", "A single stone sarcophagus sits in the tiny nook. Thick films of dust and veils of spider silk cover the surface of the sarcophagus, off to the side where Grimr had laid it to rest after opening it." + //
                        "The priestess within stares up at the ceiling with covered eyes, her hand curled around nothing. " + //
                        "Grimr stands at her side, hands at the lip of the Sarcophagus. \n" + //
                        "Back up the stairs lies the Treasure Stash by the Altar.");
                    convoNumber = 1;
                    NPC Grimr = Game.location.removeNPC("GRIMR");
                    Room.WorldExplored.get("Treasure Stash Beyond the Pit").addNPC("GRIMR", Grimr);

            }
        }
        return convoNumber;
    }

    public void convo1(){//carved horse convo
        if (Game.location.getName().equals("Treasure Stash Beyond the Pit")){
            say("Your gift... It just reminds me of a simpler time, I suppose. The Dragon of the place, "+
            "and the secrets they alluded to... I am not ready to tell you the truth of them. But I will. "+
            "Before this is all over, I will tell all of you the truth. Believe me.");
            Game.ending2 = true;
        }
    }
    
}
