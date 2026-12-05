package TextAdventure;

public class ChainedDragon extends NPC{

    protected static boolean canTalkDragon;
    private int convoNumber;

    public ChainedDragon(){
        super("CHAINEDDRAGON");
        canTalkDragon = false;
        convoNumber = 0;
    }

    @Override
    public void talk(){
        if (canTalkDragon == false){
            Game.print("The dragon is raging, Myra cannot safely talk to the dragon!");
        }
        else if(canTalkDragon == true){
            switch(convoNumber){
                case 0:
                    convo0();
                    break;
                case 1:
                    convo1();
                    break;
                case 2:
                    convo2();
                    break;
                case 3:
                    convo3();
                    break;
                case 4:
                    convo4();
                    break;
                case 5:
                    convo5();
                    break;
            }
        }
    }

    public int convo0(){//prayerbook answer
        Game.print("The two heads of the dragon look at Myra.");
        say("LITTLE PRIESTESS... YOUR PRAYER IS INCOMPLETE. FINISH IT.");
        String[] responses = {
            "I am... Fire.",
            "I am... Water.",
            "I am... Hope."
        };
        int option = getResponse(responses);
        switch(option){
            case 1:
                say("FIRE? GIFT OF THE OASIS? YOU ARE NO PRIESTESS OF OURS.");
                Game.print("And the dragon attacks!");
                Game.print("Game Over!\nLoading Last Save!");
                Game.loadGame();
                break;
            case 2:
                say("WATER? PERHAPS YOU COULD HAVE FOOLED A LESSER BEAST, BUT NOT I!");
                Game.print("And the dragon attacks!");
                Game.print("Game Over! \nLoading Last Save!");
                Game.loadGame();
                break;
            case 3:
                Game.print("The dragon digests Myra's answer. Slowly, it lowers itself to lay down once more, one head resting on its crossed claws.");
                say("HOPE... YES. IT HAS BEEN A LONG TIME, LITTLE ONE. LONG SINCE I HAVE KNOWN THE LIGHT OF HOPE. IT IS YOUR GREATEST GIFT, AS YOU SAY. PERHAPS IT COULD ONE DAY LIVE WITHIN ME. BUT UNTIL THAT DAY COMES, CARRY THE TORCH FOR ME. TAKE THIS SMALL FRAGEMENT OF MY POWER, AND GO FORTH.");
                Game.inventory.add(new DragonBlessing());
                Game.location.setRoomDesc("Dragon's Chamber", "The Chained Dragon, now soothed, is open to talking freely with Myra! The calmness of the Dragon suits it, and her continued survival, much better. It also allows her to get a better look at the chamber around her. The walls are finely decorated where they aren't destroyed--scarred by the dragon's fury at its imprisonment--similar to the decorated hall leading to the library. The floor is in much worse shape, carved tiles cracked and weathered by the known forces of time and draconic rage. Up is the Antechamber. For a moment, Myra thinks she sees a door behind the Chained Dragon, but when she looks again, she sees nothing. Perhaps she could ask about it?");
                convoNumber = 1;
                break;
        }
        return convoNumber;
    }

    public int convo1(){
        Game.print("The two heads of the dragon look at Myra.");
        say("YOU HAVE QUESTIONS, LITTLE PRIESTESS?");
        String[] responses = {
            "Do you know where the Dragon-Hearted are?",
            "Is there another door in this room?",
            "No. Thank you for your blessing."
        };
        int option = getResponse(responses);
        switch(option){
            case 1:
                say("THE DRAGON-HEARTED...? WHAT A SILLY QUESTION. THEY STAND BEFORE ME.");//more about dragon-hearted, win condition. 
                convoNumber = 2;
                break;
            case 2:
                say("YES. BUT I WILL NOT ALLOW YOU PASSAGE. THAT PLACE, MUCH LIKE THIS CHAMBER, IS ONE OF AN ACIENT SEALING RITE. THE ONE CALLED THE ORIGIN... SHE WAS SEALED BY AN LONG GONE PRIESTESS OF YOUR ORDER. THAT SEAL WAS OF A SPECIAL NATURE--A MIRRORED SEAL, WHICH SEALED BOTH THE EVIL OF THE ORIGIN AND THE ONE LEFT TO FIGHT HER. AS YOU KNOW, THAT SEAL IS NO MORE. IT WOULD ONLY HARM THE HEART OF THAT NOBLE DRIFTER TO UNVEIL THAT WOUND TO THE EYES OF THEIR NEW FRIENDS.");
                Game.print("It seems Grimr still hasn't shared all they know. Or rather, their part in everything. But, looking at their face, what little Myra can see of it behind their scarf and mask, tells her that Grimr has shared all they are willing to, for now.");
                convoNumber = 3;//same convo minus this path.
                break;
            case 3: 
                say("YOU ARE WELCOME, LITTLE ONE.");
                convoNumber = 1;//same convo
                break;
        }
        return convoNumber;
    }

    public int convo2(){
        Game.print("The two heads of the dragon look at Myra.");
        say("YOUR DISBELIEF IS CLEAR, LITTLE PRIESTESS.");
        String[] responses = {
            "What do you mean, 'They stand before me'? We search for the Dragon-Hearted--our world is assailed by hate and distrust, please do not speak in platitudes!",
            "Nevermind, it's not important."
        };
        int option = getResponse(responses);
        switch(option){
            case 1:
                Game.print("For a long moment, the dragon merely looks at Myra and her friends. Sigurd shuffles, trying to get Myra out of the front row without drawing attention. He's unsuccessful on both fronts.");
                say("I DO NOT DECIEVE YOU. PERHAPS MY YOUNGER KIN ARE INCAPABLE OF SEEING YOU FOR WHAT YOU ARE, BUT MY EYES ARE UNCLOUDED. I HAVE MET THOSE WHO FIGHT THE FORCED OF HATE BEFORE. I KNOW YOU.");
                Game.print("The dragon sighs.");
                say("OR PERHAPS YOUR CONFUSION IS BORN OF A DIFFERENT CONCERN. DESTINY, AS YOU HUMANS CALL IT. THE DRAGON-HEARTED YOU SEARCH FOR ARE FIGURES OF GLOWING LEGEND, PARAGONS OF THEIR VIRTUES, PREPARED AT ALL TIMES TO BEAT BACK EVIL WHERE IT DARES RISE TO OPPOSE THEM.");
                Game.print("Myra nods, slowly.");
                say("DOES IT SCARE YOU, THE CHANCE THAT I AM RIGHT? THAT THERE IS NO PERFECT BEING OF GOOD ON WHOM YOU CAN REST YOUR BURDEN? YOU HAVE FOUGHT THUS FAR WITH THE HOPE THAT IT WILL END WHEN THE 'TRUE HEROES' RISE TO TAKE YOUR PLACE. I AM SORRY TO TAKE THAT DREAM FROM YOU.");
                Game.print("Silence reigns in the chamber, thick as smoke.");
                say("FATE, AS YOU HUMANS THINK IT, IS SOMETHING I HAVE NEVER KNOWN TO MANIFEST. ONLY THIS: STORIES OF HOPE PLANT THE SEEDS FOR THEM TO MANIFEST. YOU HAVE COME FAR IN YOUR WANT TO HELP OTHERS, MUST YOUR BURDEN BE SO DIFFERENT IF THE STORY IS ABOUT YOU?");
                Game.canWin = true;
                convoNumber = 4;//1 minus dragon hearted route
                break;
            case 2: 
                say("PERHAPS NOT.");
                convoNumber = 2;//must accept truth to move on.
        }
        return convoNumber;
    }

    public int convo3(){
         Game.print("The two heads of the dragon look at Myra.");
        say("YOU HAVE QUESTIONS, LITTLE PRIESTESS?");
        String[] responses = {
            "Do you know where the Dragon-Hearted are?",
            "No. Thank you for your blessing."
        };
        int option = getResponse(responses);
        switch(option){
            case 1:
                say("THE DRAGON-HEARTED...? WHAT A SILLY QUESTION. THEY STAND BEFORE ME.");//more about dragon-hearted, win condition. 
                convoNumber = 2;
                break;
            case 2: 
                say("YOU ARE WELCOME, LITTLE ONE.");
                convoNumber = 3;//same convo
                break;
        }
        return convoNumber;
    }

    public int convo4(){
        Game.print("The two heads of the dragon look at Myra.");
        say("YOU HAVE QUESTIONS, LITTLE PRIESTESS?");
        String[] responses = {
            "Is there another door in this room?",
            "No. Thank you for your blessing."
        };
        int option = getResponse(responses);
        switch(option){
            case 1:
                say("YES. BUT I WILL NOT ALLOW YOU PASSAGE. THAT PLACE, MUCH LIKE THIS CHAMBER, IS ONE OF AN ACIENT SEALING RITE. THE ONE CALLED THE ORIGIN... SHE WAS SEALED BY AN LONG GONE PRIESTESS OF YOUR ORDER. THAT SEAL WAS OF A SPECIAL NATURE--A MIRRORED SEAL, WHICH SEALED BOTH THE EVIL OF THE ORIGIN AND THE ONE LEFT TO FIGHT HER. AS YOU KNOW, THAT SEAL IS NO MORE. IT WOULD ONLY HARM THE HEART OF THAT NOBLE DRIFTER TO UNVEIL THAT WOUND TO THE EYES OF THEIR NEW FRIENDS.");
                Game.print("It seems Grimr still hasn't shared all they know. Or rather, their part in everything. But, looking at their face, what little Myra can see of it behind their scarf and mask, tells her that Grimr has shared all they are willing to, for now.");
                convoNumber = 5;//goes to repeat convo
                break;
            case 3: 
                say("YOU ARE WELCOME, LITTLE ONE.");
                convoNumber = 4;//same convo
                break;
        }
        return convoNumber;
    }

    public int convo5(){
        say("THANK YOU FOR SPEAKING WITH ME, LITTLE ONE. IT HAS BEEN TOO LONG.");
        convoNumber = 5;
        return convoNumber;
    }
}
