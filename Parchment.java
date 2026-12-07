package TextAdventure;

public class Parchment extends Item {
    
    public Parchment(){
        super("PARCHMENT", "Posted on the wall, almost reminiscent of the job postings on the community board back home. Only, Myra can't read a word. Which... Is a little odd. \n" + //
                        "Just considering she had no trouble with the puzzle in the Strange Room. It almost looks like the pictograph-based language of Tatsuya's homeland. \n" + //
                        "Tatsuya follows her gaze, hums, and pulls one from the wall. Or, what they had assumed was the wall. With a pice gone, the ruse is unveiled: \n" + //
                        "The papers cover a doorway. Pulling the papers away, Tatsuya puts them neatly in a pile.", true);//taken by Tatsuya
    }

    @Override 
    public void look(){
        if (Game.location.getName().equals("Treasure Stash by the Altar"))
        Game.print(getItemDesc());
        Game.location.getExit(5).setIsLocked(false);
        Game.location.setRoomDesc("Treasure Stash by the Altar", "Glittering gold coins; runes and long lost tales on finely aged parchment; bangles encrusted with precious stones and imported shells: " + //
                        "the valuables of an ancient society, left to be erroded by the sands of time like all treasure. " + //
                        "None remain that would miss these treasures... Perhaps something small, for the road? \nNorth lies the Altar.\nDown lies the Hidden Tomb.");
        this.setItemDesc("Ancient parchment piled neatly by Tatsuya. "+
        "Myra still can't read the script, but she squats down to admire the characters anyway.");
    }

}
