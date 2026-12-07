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
        this.setItemDesc("Ancient parchment piled neatly by Tatsuya. "+
        "Myra still can't read the script, but she squats down to admire the characters anyway.");
    }

}
