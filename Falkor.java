package TextAdventure;

public class Falkor extends NPC{

    public Falkor(){
        super("FALKOR");
    }

    @Override
    public void talk(){
        if (Game.location.getName().equals("Library")){
            Game.print("Falkor waves Myra closer. She obliges, careful to avoid the puddle that was once a book. Then Falkor signs, their gauntlets clicking.");
            say("I will look for surviving books. There must be something here to lead us on the right path.");
            Game.print("Myra nods, and goes to help rifle through the books. She has to stop as soon as her fingers sink into the damp mass of pages. "+
            "Myra shudders, apologizes, and sits in the corner of the Library. Falkor gives her a thumbs up.\n"+
            "...\nMyra isn't sure how long she and the others wait--at some point Anarkan starts painting runes with the paper... mush? Pulp? "+
            "Myra watches in a mix of disgust and intrigue. Anarkan catches her staring and waggles her pulpy fingers at her."+
            "Falkor approaches as silently as they are able in their armor, tapping her shoulder.");
            say("For you.");
            Game.print("Falkor gives Myra the Faded Prayerbook!");
            Game.inventory.add(new FadedPrayerbook());
        }
    }
}