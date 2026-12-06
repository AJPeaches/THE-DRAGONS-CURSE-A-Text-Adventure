package TextAdventure;

public class Tatsuya extends NPC{
    public Tatsuya(){
        super("TATSUYA");
    }
    
    @Override 
    public void talk(){
        if (Game.location.getName().equals("Treasure Stash by the Altar")){
            Game.print("Tatsuya is absorbed in his examination of the parchement--reading something egarly in a script Myra doesn't read.");
            say("These scripts... Could they be...?");
            Game.print("Tatsuya jolts, looking up at Myra. He gives a sheepish smile before handing her a loose sheet of parchment.");
            say("Take a look at these... I think they're the lost ending chapters of 'Dreams of the Lotus Whisperer'.");
            Game.print("Myra reminds Tatsuya that she can't actually understand his mother tongue. Tatsuya nods, but points to a specific character at the top of her sheet.");
            say("Will you help me look for this kanji? You don't need to understand a word, only to look.");
            Game.print("Well. Maybe she can help, even in her limited capacity. Myra commits the pictograpgh to memory and returns the sheet of parchment to Tatsuya.");
        }
    }
}
