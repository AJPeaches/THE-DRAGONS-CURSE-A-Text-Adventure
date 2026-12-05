package TextAdventure;

public class World {
    public static Room buildWorld (){
        Room OutsideThePyramid = new Room ("Outside the Pyramid");
        Room Entrance = new Room ("Entrance");
        Room ThePit = new Room ("The Pit");
        Room TreasureStashBeyondThePit = new Room ("Treasure Stash Beyond the Pit");
        Room StrangeRoom = new Room ("Strange Room");
        Room SealedChamber = new Room ("Sealed Chamber");
        Room CentralChamber = new Room ("Central Chamber");
        Room ThornHall = new Room ("Thorned Hall");
        Room DesertLilysCage = new Room ("Desert Lily's Cage");
        Room Altar = new Room ("Altar");
        Room TreasureStashByTheAltar = new Room ("Treasure Stash by the Altar");
        Room DecoratedHall = new Room ("Decorated Hall");
        Room Library = new Room ("Library");
        Room Antechamber = new Room ("Antechamber");
        Room HiddenTomb = new Room ("Hidden Tomb");
        Room DragonsChamber = new Room ("Dragon's Chamber");
        
        //Exterior
        OutsideThePyramid.addExit(Entrance, 1);//west
        OutsideThePyramid.addItem("DOORS", new Item ("DOORS", true));
        //Entrance
        Entrance.addExit(OutsideThePyramid, 0);//east
        Entrance.addExit(CentralChamber, 5);//down
        Entrance.addExit(ThePit, 2);//north
        Entrance.addExit(StrangeRoom, 3);//south
        Entrance.addItem("PEDESTAL", new Item("PEDESTAL", true));
        Entrance.addItem("CRYSTALCASE", new CrystalCase());
        //Crystal Puzzle
        StrangeRoom.addExit(Entrance, 2);//north
        StrangeRoom.addExit(SealedChamber, 3);//south
        StrangeRoom.addNPC("SIGURD", new Sigurd());
        //Sealed Room
        SealedChamber.addExit(StrangeRoom, 2);
        SealedChamber.addItem("SHELF", new Item("SHELF", true));
        SealedChamber.addItem("RUSTEDKEY", new RustedKey());//unlocks pit, changes to broken key on use.
        SealedChamber.setIsLocked(true);//requires blue crystal
        //Pit
        ThePit.addExit(Entrance, 3);//south
        ThePit.addExit(TreasureStashBeyondThePit, 2);//north
        ThePit.setIsLocked(true);//requires RUSTEDKEY to unlock
        //Treasure Room 1
        TreasureStashBeyondThePit.addExit(ThePit, 3);//south
        TreasureStashBeyondThePit.setIsLocked(true);//requires dragon's blessing to cross pit & misshapen key to open door
        //Temple Center
        CentralChamber.addExit(Entrance, 4);//up
        CentralChamber.addExit(ThornHall, 2);//north
        CentralChamber.addExit(Altar, 3);//south
        CentralChamber.addExit(Antechamber, 5);//down
        //Thorn Hall
        ThornHall.addExit(CentralChamber, 3);//south
        ThornHall.addExit(DesertLilysCage, 2);//north
        ThornHall.addItem("BRIARS", new Item("BRIARS", true));
        ThornHall.addNPC("ANARAKAN", new Anarakan());//tries to burn vines, leave and come back after fixing key
        //Lily Room
        DesertLilysCage.addExit(ThornHall, 3);//south
        DesertLilysCage.addItem("TARNISHEDKEY", new TarnishedKey());//unlocks door to library. 
        DesertLilysCage.setIsLocked(true);//requires fire spell to unlock, thorns block way.
        //Altar
        Altar.addExit(CentralChamber, 2);//north
        Altar.addExit(TreasureStashBeyondThePit, 3);//south
        Altar.addItem("CANDLE", new Item("CANDLE", true));//Melted onto altar
        //Treasure Room 2
        TreasureStashByTheAltar.addExit(Altar, 2);//north
        TreasureStashByTheAltar.addExit(HiddenTomb, 5);//down
        TreasureStashByTheAltar.addNPC("TATSUYA", new Tatsuya());//helps find hidden tomb
        TreasureStashByTheAltar.addItem("PARCHMENT", new Parchment());
        //Hidden Tomb
        HiddenTomb.addExit(TreasureStashByTheAltar, 4);//up
        HiddenTomb.addItem("ANCIENTAMULET", new AncientAmulet());
        HiddenTomb.setIsLocked(true);//requires looking at parchment to unlock
        HiddenTomb.addItem("SARCOPHAGUS", new Sarcophagus());
        HiddenTomb.addNPC("GRIMR", new Grimr());//opens sarcophagus
        //Antechamber
        Antechamber.addExit(CentralChamber,4);//up
        Antechamber.addExit(DragonsChamber, 5);//down
        Antechamber.addExit(DecoratedHall, 2);//north
        //Decorated Hall
        DecoratedHall.addExit(Antechamber,3);//south
        DecoratedHall.addExit(Library, 2);//north
        //Library
        Library.addExit(DecoratedHall, 3);//south
        Library.addItem("FADEDPRAYERBOOK", new FadedPrayerbook());
        Library.setIsLocked(true);//Requires TARNISHEDKEY to unlock
        Library.addNPC("FALKOR", new Falkor());
        //Dragon Chamber
        DragonsChamber.addExit(Antechamber, 4);//up
        DragonsChamber.addNPC("CHAINED DRAGON", new ChainedDragon());

        return OutsideThePyramid;//Start game in exterior
    }

    public static void UpdateRoomDesc(){
        if (Game.findInventoryItem("CRYSTALCASE")!=null){//update text minus crystal case
            Game.location.setRoomDesc("Entrance", "The dusty interior of the Pyramid, lit by torchlight and thin rays of sunlight, stands solemnly around Myra. "+
            "The central pedestal, now without its object of display, is oddly lonely. "+
            "There sit three doorways, each with smaller stone doors blocking the way. "+
            "Straight ahead lies a cracked door, through a small gap Myra can see what appear to be stairs descending further into the darkness of the pyramid. "+
            "At the right and left two undamaged doors stand strong, twins except for how the right has a small keyhole in its surface. "+
            "East lies the Exit. North lies the Pit. South lies the Strange Room. Down lies the Center of the Temple.");
        }
        if (Game.location.getName().equals("Entrance")){//if location entrance, used to update what doors are open
            if (Game.location.getExit(3).checkIsLocked()==false && Game.findInventoryItem("CRYSTALCASE")!=null){//if pit unlocked and has taken crystal case
                Game.location.setRoomDesc("Entrance", "The dusty interior of the Pyramid, lit by torchlight and thin rays of sunlight, "+
                "stands solemnly around Myra. The central pedestal, now without its object of display, is oddly lonely. "+
                "There sit three doorways, only one still blocked by its door, cracked enough to reveal stairs descending into inky darkness. "+
                "The near-twin doors are out of view, flush with the tops of their doorways. "+
                "East lies the Exit. North lies the Pit. South lies the Strange Room. Down lies the Center of the Temple.");
            }//below is if all doors are open
            else if(Game.location.getExit(3).checkIsLocked()==false && Game.findInventoryItem("CRYSTALCASE")!=null && Room.WorldExplored.containsKey("Central Chamber")){
                Game.location.setRoomDesc("Entrance", "The dusty interior of the Pyramid, lit by torchlight and thin rays of sunlight, "+
                "stands solemnly around Myra. The central pedestal, now without its object of display, is oddly lonely. "+
                "There sit three doorways, all open. To the west stairs descending into inky darkness. "+
                "The near-twin doors are out of view, flush with the tops of their doorways. "+
                "East lies the Exit. North lies the Pit. South lies the Strange Room. Down lies the Centeral Chamber.");
            }


            if (Game.canWin==true && Game.location.getName().equals("Outside the Pyramid")){//ending 1
                Game.location.setRoomDesc("Outside the Pyramid", "Myra and her friends step out into the waning sunlight. "+
                "The dunes, long ago awash with life, are silent for a moment. "+
                "Orange stains the scenery, the dying warmth of the way only just beginning to lose to the night's chill."+
                "Myra, Sigurd, Anarakan, Falkor, Tatsuya, and Grimr are forever changed by their discovery. "+
                "Never again will they be contented by thoughts of returning to normalcy, to the lives they lived before they struck out on adventure. "+
                "Myra wonders, fleetingly, why it must be her? Then she wonders if everything has been leading her down this path. Her mother's death. "+
                "Her meeting Sigurd the way she did. Even her connection to the Old Order. Was it all to prepare her for her destiny? "+
                "Or, maybe, was it to shape her into the kind of person that would leave all she knew behind for the good of everyone else? "+
                "She looks at her friends, and sees... Her friends. How can they be anything else? "+
                "How can they be Dragon-Hearted, scared as they are?"+
                "\n..."+
                "But... Didn't they say that courage is not the abscence of fear, but the will to move on despite it?"+
                "\n..."+
                "Is she that brave?"+
                "\n..."+
                "Maybe it's okay, if she doesn't know. If none of them do. Because she knows that they'll never stop fighting for the chance for it to be true."+
                "They have too much to lose to give up now.");
                Game.print("Congradulations! You've Won Dragon's Curse: Find the Dragon-Hearted! \n Thank you for playing my game, and I hope you enjoyed it!");
            }
        }
    }
    // //testing main for lab 2
    // public static void main (String [] args){
    //     Room CurrentRoom = buildWorld();
    //     CurrentRoom = CurrentRoom.getExit(1);
    //     System.out.println(CurrentRoom);//entrance
    //     CurrentRoom = CurrentRoom.getExit(2);
    //     System.out.println(CurrentRoom);//pit
    //     CurrentRoom = CurrentRoom.getExit(2);
    //     System.out.println(CurrentRoom);//Treasure room 1
    //     CurrentRoom = CurrentRoom.getExit(3);
    //     System.out.println(CurrentRoom);//pit again
    //     CurrentRoom = CurrentRoom.getExit(3);
    //     System.out.println(CurrentRoom);//entrance again
    // }
}
//currentRoom.setName("New Room");
// currentRoom.setDesc("It's brown and sandy I guess?");
// System.out.println(" "+currentRoom+".");