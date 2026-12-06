package TextAdventure;

public class Parchment extends Item {
    
    public Parchment(){
        super("PARCHMENT", true);//taken by Tatsuya
    }

    @Override 
    public void look(){
        if (Game.location.getName().equals("Treasure Stash by the Altar"))
        Game.print(getItemDesc());
        Game.location.getExit(5).setIsLocked(false);
        this.setItemDesc("PARCHMENT", "Ancient parchment piled neatly by Tatsuya. "+
        "Myra still can't read the script, but she squats down to admire the characters anyway.");
    }

}
