package TextAdventure;

public class BrokenKey extends Item {

    public BrokenKey(){
        super("BROKENKEY", false);
    }
    @Override
    public void useItem(){//TO DO: Broken key will be recombined into Misshapen Key with the eternal fire of the altar candles, and will help Anarkan understand the fire spell to burn the thorns. 
        if (Game.location.getName().equals("Altar")){
            Game.print("Looking down at one of the enchanted candles, Myra pulls the broken pieces of the rusty key from her pocket and hands them to Anarakan. Anarakan rolls her eyes.");
            Game.print("'What am I, your oven mitt?' Myra goes to apologize, then Anarakan smiles teasingly. 'I've got you.'");
            Game.print("Anarakan weaves a small enchantment with a murmur, holding the pieces of the broken key over the flame. Slowly the rust burns away and the metal reddens and gradually reforms into a single key once more. Anarakan pulls it from the flame, kissing her teeth.");
            Game.print("Anarakan swears. 'Sorry, it's a little... Lopsided.' Anarakan s");
            removeFromInventory(BrokenKey BROKENKEY);
            addToInventory(MisshapenKey MISSHAPENKEY);
        }
        //else {
            Game.print ("The rusty key, now in pieces, sits in Myra's pocket. She shudders to think of the stains it will leave in her white robes. But the key is broken, unfit to open any lock. How can she use a keyless key?"); 
    }

    @Override 
    public void addToInventory(){
        Game.inventory.add(BROKENKEY);//Add specific inherited item
    }

    @Override 
    public void removeFromInventory(BrokenKey b){
        Game.inventory.remove(b);
    }
}
