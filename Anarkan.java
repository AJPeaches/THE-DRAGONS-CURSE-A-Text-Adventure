package TextAdventure;

public class Anarkan extends NPC {

    protected boolean triedThorn;
    protected static boolean hasBKey; //broken key broken or not
    protected boolean fixedKey; //misshapen key made or not
    protected boolean canFixKey;
    private int convoNumber;

    Room altar = Room.WorldExplored.get("Altar");
    Room thornedhall = Room.WorldExplored.get("Thorned Hall");

    public Anarkan(){
        super("ANARKAN");
        triedThorn = false;
        convoNumber = 0;
    }

    @Override
    public void talk(){
        switch(convoNumber){
            case 0:
                convo0();//try to burn thorns.
                break;
            case 1:
                convo1();//set up fix key
                break;
            case 2:
                convo2();//burm thorns
                break;
        }
    }

    @Override 
    public void give(Item i){//give broken key to get misshapen key
        if (canFixKey == true && i.getItemName().equals("BROKENKEY")){
            if(Game.location.getName().equals("Altar")){
                Game.print("Looking down at one of the enchanted candles, Myra pulls the broken pieces of the rusty key from her pocket and hands them to Anarkan. Anarkan rolls her eyes.");
                say("What am I, your oven mitt?");
                Game.print("Myra goes to apologize, but Anarkan smiles teasingly.");
                say("I've gotcha, don't sweat it.");
                Game.print("Anarkan weaves a small enchantment with a murmur, holding the pieces of the broken key over the flame. Slowly the rust burns away and the metal reddens and gradually reforms into a single key once more. Anarkan pulls it from the flame, kissing her teeth.");
                say("Damn. Sorry, it's a little... Lopsided.");
                Game.inventory.remove(Game.findInventoryItem("BROKENKEY"));
                Game.inventory.add(new MisshapenKey());
                hasBKey = false;
                fixedKey = true;
                Game.print("Anarkan nods appraisingly at her handiwork.");
                say("Actually, since I've gotten a feel for the flame, I might be able to... Not replicate it, exactly, but...");
                Game.print("Anarkan steps away from the altar, snapping her fingers.");
                say("Tell you what, I'll go back to that hallway with the vines, and you just meet me there when you're ready to give it another shot. No rush, it'll give me some time to practice.");
                altar.setRoomDesc("Altar", "Myra's attention still caught by the flickering of candlelight. " + //
                    "An altar to some forgotten God decays beneath centuries, if not millennia, of dust. " + //
                    "There is the gentle scent of beeswax and something bright, sweet, almost herbal. " + //
                    "South, through an open door, is the glint of gold.\n" + //
                    "South lies the Treasure Stash by the Altar. \n" + //
                    "North lies Central Chamber.");
                NPC Anarkan = Game.location.removeNPC("ANARKAN");
                Room.WorldExplored.get("Thorned Hall").addNPC("ANARKAN", Anarkan);
                thornedhall.setRoomDesc("Thorned Hall", "Gnarled vines curl throughout the winding hall, blocking forward progression. " + //
                                        "Just visible beyond the briars sits a door. But despite the astounding awe this hall should envigor, Myra can sense a presence coming from the brambles--" + //
                                        "an enchantment of some sort. \n" + //
                                        "Anarkan stands against the wall near the entrance of the hall, looking at the briars. \n" + //
                                        "South is the Central Chamber. \n" + //
                                        "North is the Thorns' Ward.");
                convoNumber = 2;
            }
            else {
                Game.print("Anarkan can't take the RUSTEDKEY here!");
            }
        }
    }
    
    public int convo0(){//thorn room convo 1
        Game.print("Anarkan looks up at Myra with a smile as she approaches. Then Anarkan looks back at the the briars, a mix of plain distraction and interest twinkling in her scarlet eyes.");
        say("Hey Myra... Sorry, did you need something?");
        String [] responses = {
            "Do you think we can burn those thorns?",
            "Nope. Just checking in."
        };
        int option = getResponse(responses);
        switch(option){
            case 1:
                say("Maybe, maybe not. I'm happy to try with you.");
                Game.print("Anarkan's smile goes a little wicked. Myra and Anarkan pool their mana for a powerful spell. Making eye contact, on the same breath they cast a mighty blast of fire! For a moment, the briars burn away... Then, they regrow, creeping back stronger through the ashes.");
                say("Huh. That... is very interesting. Let's take a break and come back to it though.");
                Game.print("Myra nods. Anarkan steps back into step with the others easily.");
                NPC Anarkan = Game.location.removeNPC("ANARKAN");
                altar.addNPC(getNPCName(), Anarkan);
                altar.setRoomDesc("Altar", "The first thing that catches Myra's attention is the flickering of candlelight. " + //
                    "An altar to some forgotten God decays beneath centuries, if not millennia, of dust. " + //
                    "There is the gentle scent of beeswax and something bright, sweet, almost herbal. Scented candles? " + //
                    "South, through an open door, is the glint of gold.\n" + //
                    "Anarkan lingers by the Altar, deep in thought. \n"+
                    "South lies the Treasure Stash by the Altar. \n" + //
                    "North lies Central Chamber.");
                Game.location.setRoomDesc("Thorned Hall", "Gnarled vines curl throughout the winding hall, blocking forward progression." + //
                    "Just visible beyond the briars sits a door. But despite the astounding awe this hall should envigor, Myra can sense a presence coming from the brambles--an enchantment of some sort. \n"+
                    "South is the Central Chamber. \n" + //
                    "North is the Thorns' Ward.");
                triedThorn = true;
                convoNumber = 1;//altar convo 1
                break;
            case 2:
                say("Oh, no, I'm fine. Don't these vines seem a little strange to you, though?");
                convoNumber = 0;
                break;
        }
        return convoNumber;
    }

    public int convo1(){//Altar convo
        if (Game.location.getName().equals("Altar")){
            Game.print("Anarkan admires the flames of the candles, ever burning.");
            say("Some real interesting enchantments they left here, huh?");
            String [] responses = {
                "Yeah. Think we can use it for anything?",
                "Mhmm. The candles smell nice."
            };
            int option = getResponse(responses);
            switch(option){
                case 1:
                    if (triedThorn == true){
                        say("You know... I was just thinking the same thing. These should do nicely to burn those thorns...");
                        Game.print("Myra and Anarkan approach the altar. Anarkan reaches out to take a candle...");
                        Game.print("Her brows bunch together. She tugs again. Plants a foot on the edge of the altar--Myra winces--and tries to leverage it off.");
                        say("Now that. Is very stuck. But. I uh, guess I could just hang out here for a bit. Try and figure out the enchantment the old fashioned way. "+
                        "The really old fashioned way. Pre-spellbook--");
                        Game.print("Myra cuts her off. It's fine, really. They can go try and do something else while she gets to it.");
                        if (hasBKey == true){
                            say("Actually, do you still have that busted key?");
                            Game.print("Maybe Myra should give it to Anarkan...? Not like she can think of anything better to do with it.");
                            canFixKey = true;  
                        }
                    }
                    else {
                        say("I'm not sure. It's not like any place but the stairs are dark enough to justify taking a candle... "+
                            "Tell you what, why don't we have another look around, and if we come back here I'm sure I'll have something for you by then.");
                    }
                    break;
                case 2:
                    say("The candles do smell nice. Not too overpowering, but it doesn't disappear into the background. Wonder why though.");
                    Game.print("Myra nods. She can't think of an altar she used that didn't smell of anything other than incense or beeswax.");
                    convoNumber = 1;
            }
        } else{
            Game.print("Anarkan doesn't have anything to say about this room!");
        }
        return convoNumber;
    }

    public void convo2(){//Thorn convo 2
        if (Game.location.getName().equals("Thorned Hall") && fixedKey==true){
            Game.print("Anarkan smiles at Myra as she steps into the Thorned Hall.");
            say("Ready to give it a shot, Frankincense?");
            String [] responses = {
                "You know it!",
                "Not yet, sorry."
            };
            int option = getResponse(responses);
            switch(option){
                case 1:
                    Game.print("Anarkan claps, rubbing her palms together like a scheming fly.");
                    say("I've been looking forward to this since we saw this room!");
                    Game.print("Once more, Myra and Anarkan pool their mana. Only this time, in a clockwork little flare Anarkan weaves an additional charm. "+
                    "When the flames burst forth, at first it seems they fare as well as last time. "+ 
                    "But then the flame smolders, the vines are forced to recede, and kept in a standstill of ash and embers.");
                    say("I don't know about you, Myrhh, but I count that as a success.");
                    Game.print("Myra agrees. Crossing the hall to the door, careful to avoid the red-hot flames, Myra watches as the last of the vines holding together the door fall away, and the Thorn's Ward is revealed in a crash of stone.");
                    Game.location.getExit(2).setIsLocked(false);
                    Game.location.setRoomDesc("Thorned Hall", "The winding hall is thick with ash and heat, a furnace stretched into a castle hall. "+
                        "The only hint of greenery lies in the Desert Lily's Cage--bright silver and moon white.\n"+ 
                        "North is the Desert Lily's Cage. \nSouth is the Central Chamber.");
                    Game.location.removeNPC("ANARKAN");
                    Game.location.removeItem("BRIARS");
                    break;
                case 2:
                    Game.print("Anarkan nods, leaning against the wall and closing her eyes as if in meditation.");
                    say("All good. Just let me know when you're ready. No rush beyond that of our quest.");
            }
        }
        else {
            Game.print("Anarkan doesn't have anything to say about this room!");
        }

    }

}
