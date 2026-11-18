package TextAdventure;

public class RustedKey extends Item {

    private boolean usedRustedKey;

    public RustedKey(){
        super("RUSTEDKEY", false);
        usedRustedKey = false;
    }

    @Override
    public void useItem(){
        if (Game.location.getName().equals("Entrance")){
            if (Game.location.getExit(2).checkIsLocked() == true){
                if (usedRustedKey == true){
                    Game.print("Myra already used the Rusted Key!");
                }
            else {
                Game.print("Myra peers into the small hole in the hulking stone door. She looks back at her friends, eyeing her with a mix of curiousity and skepticism(She can't see Falkor's eyes, but they radiate mild judgement) She shrugs, and slides the rusty key into the hole. A click, and the door grinds up and open. The key goes with it, snapping in two as it catches on the doorway.");
                Game.print("'Thats's not very well designed' muses Tatsuya. Grimr sighs, long suffering. 'They probably didn't want people wandering around their temple.' 'Or out.' Sigurd says, eyeing the stone door--now flush with the top of the doorway--as if it might fall back down. Falkor scoops of the piece of the broken key and wordlessly hands them to Myra. 'Thanks.'");
                Game.location.getExit(2).setIsLocked(false);
                usedRustedKey = true;
                Game.removeFromInventory("RUSTEDKEY");
                Game.addToInventory("BROKENKEY");;
            }
            }
        }
    }
    
}
