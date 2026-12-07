package TextAdventure;

public class Sigurd extends NPC {

    public Sigurd(){
        super("SIGURD");
    }

    @Override 
    public void talk(){
        Game.print("Myra calls Sigurd over to her, trying in vain to get a look at the scrawl on the wall.");
        say("How can I help?");
        Game.print("Myra asks Sigurd to give her a little boost, pointing at the carving high on the wall. "+
        "Sigurd is faintly unimpressed but crouches to allow her to sit on his shoulders.");
        say("You know I could have just read it to you, right?");
        Game.print("This way is more fun, though. Sigurd sighs, shaking his head in defeat, but he knows she's won.");
        Game.print("Studying the wall, Myra commits the riddle to memory!");
        Game.inventory.add(new Item("CRYSTALRIDDLE", "Where the flame of Life meets its end \n" + //
                        "When ashes give way to fresh spring \n" + //
                        "I seek the End, the Beginning, of all things \n" + //
                        "I seek my end, End of Earth and Sky. \n" + //
                        "... \n" + //
                        "Then a small space, where a different hand scrawls: \n" + //
                        "Can you not hear it \n" + //
                        "Calling through the wall?", false));

    }
}
