package TextAdventure;

public class Sarcophagus extends Item{

    protected boolean lookedAtSarc;
    
    public Sarcophagus(){
        super("SARCOPHAGUS", true);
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
