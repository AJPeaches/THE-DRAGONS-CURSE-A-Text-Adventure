package TextAdventure;

import javax.swing.JOptionPane;

public class NPC {
    private String npcName;

    public NPC(String n){
        npcName = n;
    }

    public String getNPCName(){
        return npcName;
    }

    public void setNPCName(String n){
        npcName = n;
    }

    public void say(String dialogue){
        String say = npcName.toUpperCase() + "\n" + dialogue;
        Game.print(say);
    }

    public void talk(){//player command
        Game.print("Myra cannot talk to " + npcName);
    }

    public void give(Item i){//item from input
        Game.print(npcName+" doesn't want "+i.getItemName()+"!");
    }

    public int getResponse(String[] response){
        String responseList = "";
        for (int i = 0; i < response.length; i++){
            responseList += response[i] + "\n";
        }
        String input = JOptionPane.showInputDialog(null, "Choose Myra's response:\n" + responseList);
        return Integer.parseInt(input);
    }
}
