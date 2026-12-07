package TextAdventure;

public class RustedKey extends Item {

    public RustedKey(){
        super("RUSTEDKEY", "Found beyond the grasping thorns, " + //
                        "hung on a cord of twine beside an impossible blossom. " + //
                        "Eaten by rust, the shaft of the key has a thin crack running straight across " + //
                        "it. Handle with care! ", false);
    }

    @Override
    public void useItem(){
        if (Game.location.getName().equals("Entrance")){
            if (Game.location.getExit(2).checkIsLocked() == true){
                Game.print("Myra peers into the small hole in the hulking stone door. "+
                "She looks back at her friends, eyeing her with a mix of curiousity and skepticism--She can't see Falkor's eyes, "+
                "but they radiate mild judgement. She shrugs, and slides the rusty key into the hole. "+
                "A click, and the door grinds up and open. The key goes with it, snapping in two as it catches on the doorway.");
                Tatsuya tatsuya = new Tatsuya();//adding NPCS so they can talk outside of talk command.
                Grimr grimr = new Grimr();
                Sigurd sigurd = new Sigurd();
                Game.print("Tatsuya stares up at the doorway, a musing expression on his face. He nods with... acceptance?");
                tatsuya.say("Thats's not very well designed.");
                Game.print("Grimr sighs, long suffering.");
                grimr.say("They probably didn't want people wandering around their temple.");
                sigurd.say("Or out.");
                Game.print("Sigurd eyes the stone door--now flush with the top of the doorway--as if it might fall back down. "+
                "Falkor scoops of the piece of the broken key and silently hands them to Myra. She thanks them.");
                Game.location.getExit(2).setIsLocked(false);
                Game.location.setRoomDesc("Entrance", "In the center of the room sits a pedestal, lonely without its object of display. There sit three doorways, all open to Myra's prying eyes. " + //
                                        "Straight ahead stairs descend further into the darkness of the pyramid. \n" + //
                                        "East lies the Exit. \n" + //
                                        "North lies the Pit. \n" + //
                                        "South lies the Strange Room. \n" + //
                                        "Down lies the Center of the Temple.");
                Game.inventory.remove(Game.findInventoryItem("RUSTEDKEY"));
                Game.inventory.add(new BrokenKey());
                Anarkan.hasBKey = true;
            }
        }
    }
}
