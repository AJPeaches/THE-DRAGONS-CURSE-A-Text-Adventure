package TextAdventure;

public class World {
    public static Room buildWorld (){
        Room exterior = new Room ("Outside the Pyramid");
        Room entrance = new Room ("Entrance");
        Room pit = new Room ("The Pit");
        Room treasure1 = new Room ("Treasure stash beyond the Pit");
        Room crystalPuzzle = new Room ("Strange Room");
        Room sealedRoom = new Room ("Sealed Chamber");
        Room templeCenter = new Room ("Central Chamber");
        Room thornHall = new Room ("Thorny Hall");
        Room lily = new Room ("Desert Lily's Cage");
        Room altar = new Room ("Altar");
        Room treasure2 = new Room ("Treasure Stash by the Altar");
        Room decoratedHall = new Room ("Decorated Hall");
        Room library = new Room ("Library");
        Room antechamber = new Room ("Antechamber");
        Room hiddenTomb = new Room ("Hidden Tomb");
        Room dragonRoom = new Room ("Dragon's Chamber");
        
        //Exterior
        exterior.addExit(entrance, 1);//west
        exterior.addItem("DOORS", new Item ("DOORS", true));
        //Entrance
        entrance.addExit(exterior, 0);//east
        entrance.addExit(templeCenter, 5);//down
        entrance.addExit(pit, 2);//north
        entrance.addExit(crystalPuzzle, 3);//south
        entrance.addItem("PEDESTAL", new Item("PEDESTAL", true));
        entrance.addItem("CRYSTALCASE", new Item("CRYSTALCASE", false));
        //Crystal Puzzle
        crystalPuzzle.addExit(entrance, 2);//north
        crystalPuzzle.addExit(sealedRoom, 3);//south
        //Sealed Room
        sealedRoom.addExit(crystalPuzzle, 2);
        sealedRoom.addItem("SHELF", new Item("SHELF", true));
        sealedRoom.addItem("TARNISHEDKEY", new Item("TARNISHEDKEY", false));
        sealedRoom.setIsLocked(true);
        //Pit
        pit.addExit(entrance, 3);//south
        pit.addExit(treasure1, 2);//north
        pit.setIsLocked(true);//requires RUSTEDKEY to unlock
        //Treasure Room 1
        treasure1.addExit(pit, 3);//south
        treasure1.setIsLocked(true);//requires dragon's blessing to cross pit & misshapen key to open door
        //Temple Center
        templeCenter.addExit(entrance, 4);//up
        templeCenter.addExit(thornHall, 2);//north
        templeCenter.addExit(antechamber, 5);//down
        //Thorn Hall
        thornHall.addExit(templeCenter, 3);//south
        thornHall.addExit(lily, 2);//north
        //Lily Room
        lily.addExit(thornHall, 3);//south
        lily.addItem("RUSTEDKEY", new Item("RUSTEDKEY", false));//unlocks door to pit. 
        lily.setIsLocked(true);//requires fire spell to unlock
        //Altar
        altar.addExit(templeCenter, 2);//north
        altar.addExit(treasure1, 3);//south
        altar.addItem("CANDLE", new Item("CANDLE", true));//Melted onto altar
        //Treasure Room 2
        treasure2.addExit(altar, 2);//north
        treasure2.addExit(hiddenTomb, 5);//down
        //Hidden Tomb
        hiddenTomb.addExit(treasure2, 4);//up
        hiddenTomb.addItem("ANCIENTAMULET", new Item("ANCIENTAMULET", false));
        hiddenTomb.setIsLocked(true);//requires FADEDPRAYERBOOK to unlock
        //Antechamber
        antechamber.addExit(templeCenter,4);//up
        antechamber.addExit(dragonRoom, 5);//down
        //Decorated Hall
        decoratedHall.addExit(antechamber,3);//south
        decoratedHall.addExit(library, 2);//north
        //Library
        library.addExit(decoratedHall, 3);//south
        library.addItem("FADEDPRAYERBOOK", new Item("FADEDPRAYERBOOK", false));
        library.setIsLocked(true);//Requires TARNISHEDKEY to unlock
        //Dragon Chamber
        dragonRoom.addExit(antechamber, 4);//up
        dragonRoom.addItem("DRAGONSBLESSING", new DragonBlessing());

        return exterior;//Start game in exterior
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