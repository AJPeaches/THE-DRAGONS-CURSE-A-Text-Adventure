package TextAdventure;

public class Sarcophagus extends Item{

    protected static boolean lookedAtSarc;
    
    public Sarcophagus(){
        super("SARCOPHAGUS", "Crouching, but not touching the stone coffin, Myra takes a good look at the sarcophagus. \n... The carved " + //
                        "vines and flowers on the top are quite beautiful. She spies lilies and lotuses. She walks the length of the " + //
                        "sarcophagus but pauses at the hairline crack cutting cleanly through the lid, all the way through. Leaning closer " + //
                        "she can see a thin slice of what--who--rests inside. Includind a small, glinting shape. It feels importatnt. This space, " + //
                        "and this room. Grimr has to know more than they are letting on. ", true);
        lookedAtSarc = false;
    }

    @Override
    public void look(){
        if (Game.location.getName().equals("Hidden Tomb")){
            Game.print(this.getItemDesc());
            lookedAtSarc = true;
        }
    }

}
