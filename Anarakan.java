package TextAdventure;

public class Anarakan extends NPC {

    protected boolean triedThorn;
    protected boolean hasBKey; //broken key broken or not
    protected boolean fixedKey; //misshapen key made or not
    protected boolean canFixKey;
    private int convoNumber;

    public Anarakan(){
        super("ANARAKAN");
        triedThorn = false;
        convoNumber = 0;
    }

    @Override
    public void talk(){
        switch(convoNumber){
            case 0:
                convo0();//try to burn thorns.
        }
    }

    @Override 
    public void give(Item i){//give broken key to get misshapen key
        if (canFixKey == true && i.getItemName().equals("RUSTEDKEY")){
            if(Game.location.getName().equals("Altar")){
                Game.print("Looking down at one of the enchanted candles, Myra pulls the broken pieces of the rusty key from her pocket and hands them to Anarakan. Anarakan rolls her eyes.");
                say("What am I, your oven mitt?");
                Game.print("Myra goes to apologize, but Anarakan smiles teasingly.");
                say("I've gotcha, don't sweat it.");
                Game.print("Anarakan weaves a small enchantment with a murmur, holding the pieces of the broken key over the flame. Slowly the rust burns away and the metal reddens and gradually reforms into a single key once more. Anarakan pulls it from the flame, kissing her teeth.");
                say("Damn. Sorry, it's a little... Lopsided.");
                Game.inventory.remove(Game.findInventoryItem("BROKENKEY"));
                Game.inventory.add(new MisshapenKey());
                hasBKey = false;
                fixedKey = true;
                Game.print("Anarakan nods appraisingly at her handiwork.");
                say("Actually, since I've gotten a feel for the flame, I might be able to... Not replicate it, exactly, but...");
                Game.print("Anarakan steps away from the altar, snapping her fingers.");
                say("Tell you what, I'll go back to that hallway with the vines, and you just meet me there when you're ready to give it another shot. No rush, it'll give me some time to practice.");
                NPC Anarakan = Game.location.removeNPC("ANARAKAN");
                Room.WorldExplored.get("Thorned Hall").addNPC(getNPCName(), Anarakan);

        }
        else {
            Game.print("Anarakan can't take the RUSTEDKEY here!");
        }
        }
    }
    
    public int convo0(){//thorn room convo 1
        Game.print("Anarakan looks up at Myra with a smile as she approaches. Then Anarakan looks back at the the briars, a mix of plain distraction and interest twinkling in her scarlet eyes.");
        say("Hey Myra... Sorry, did you need something?");
        String [] responses = {
            "Do you think we can burn those thorns?",
            "Nope. Just checking in."
        };
        int option = getResponse(responses);
        switch(option){
            case 1:
                say("Maybe, maybe not. I'm happy to try with you.");
                Game.print("Anarakan's smile goes a little wicked. Myra and Anarakan pool their mana for a powerful spell. Making eye contact, on the same breath they cast a mighty blast of fire! For a moment, the briars burn away... Then, they regrow, creeping back stronger through the ashes.");
                say("Huh. That... is very interesting. Let's take a break and come back to it though.");
                Game.print("Myra nods. Anarakan steps back into step with the others easily.");
                NPC Anarakan = Game.location.removeNPC("ANARAKAN");
                Room.WorldExplored.get("Altar").addNPC(getNPCName(), Anarakan);
                
                triedThorn = true;
                convoNumber = 1;//altar convo 1
                break;
            case 2:
                say("Oh, no I'm fine. Don't these vines seem a little strange to you, though?");
                convoNumber = 0;
                break;
        }
        return convoNumber;
    }

    public int convo1(){//Altar convo
        Game.print("Anarakan admires the flames of the candles, ever burning.");
        say("Some real interesting enchantments they left here, huh?");
        String [] responses = {
            "Yeah. Think we can use it for anything?",
            "Mhmm. The candles smell nice."
        };
        int option = getResponse(responses);
        switch(option){
            case 1:
                say("You know... I was just thinking the same thing.");
                Game.print("Myra and Anarakan approach the altar. Anarakan reaches out to take a candle...");
                Game.print("Her brows bunch together. She tugs again. Plants a foot on the edge of the altar--Myra winces--and tries to leverage it off.");
                say("Now that. Is very stuck. But. I uh, guess I could just hang out here for a bit. Try and figure out the enchantment the old fashioned way. The really old fashioned way. Pre-spellbook--.");
                Game.print("Myra cuts her off. It's fine, really. They can go try and do something else while she gets to it.");
                if (hasBKey == true){
                    say("Actually, do you still have that busted key?");
                    Game.print("Maybe Myra should give it to Anarakan...? Not like she can think of anything better to do with it.");
                    canFixKey = true;  
                }
                break;
            case 2:
                say("The candles do smell nice. Not too overpowering, but it doesn't disappear into the background. Wonder why though.");
                Game.print("Myra nods. She can't think of an altar she used that didn't smell of anything other than incense or beeswax.");
                convoNumber = 1;

        }
        return convoNumber;
    }

}
