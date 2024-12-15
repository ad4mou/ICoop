package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.And;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.signal.logic.Not;

import java.util.ArrayList;
import java.util.List;

/*
 *	Author:      Adam
 */
public class Maze extends ICoopArea implements Logic{
    private DialogHandler ICoop;
    private final FireWall[] fireWalls = new FireWall[6];
    private final WaterWall[] waterWalls = new WaterWall[5];
    private Door door;
    private final Heart[] hearts = new Heart[4];
    private PressurePlate[] pressurePlates = new PressurePlate[2];
    private Explosif bomb;
    private ArrayList<ICoopCollectable> collectables= new ArrayList<ICoopCollectable>();
    private ArrayList <ElementalWall> walls = new ArrayList <ElementalWall>();
    private final HellSkull[] hellSkulls = new HellSkull[9];
    private final BombFoe[] bombFoes  = new BombFoe[4];
    private final List<BombFoe> bombFoes2 = new ArrayList<>();
    private final Staff[] staffs = new Staff[2];
    private final List<Staff> Staffs = new ArrayList<>();
    private boolean isCreated = false;

    public Maze(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }

    public boolean isOn(){
        if (!isCreated) return false;
        return new And(staffs[0], staffs[1]).isOn();
    }

    public boolean isOff(){
        if (!isCreated) return true;
        return new And(staffs[0], staffs[1]).isOff();
    }

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        createObjects();
        isCreated = true;
    }

    public String getTitle() {
        return "Maze";
    }

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(3, 39); //a remettre a 3,39
        else return new DiscreteCoordinates(2, 39);
    }

    private void createObjects() {
        DiscreteCoordinates[] arrivalCoordinates = new DiscreteCoordinates[2];
        arrivalCoordinates[0] = new DiscreteCoordinates(4, 5);
        arrivalCoordinates[1] = new DiscreteCoordinates(14, 15);


        door = new Door("Arena", Logic.TRUE, arrivalCoordinates,this ,  new DiscreteCoordinates(19,6), new DiscreteCoordinates(19,7));
        door.enterArea(this, door.getCurrentMainCellCoordinates());

        hearts[0] = new Heart(this, new DiscreteCoordinates(15,18));
        hearts[1] = new Heart(this, new DiscreteCoordinates(16,19));
        hearts[2] = new Heart(this, new DiscreteCoordinates(14, 19));
        hearts[3] = new Heart(this, new DiscreteCoordinates(14, 17));

        for (Heart heart : hearts){
            heart.enterArea(this, heart.getCurrentMainCellCoordinates());
            collectables.add(heart);
        }

        pressurePlates[0] = new PressurePlate(this, new DiscreteCoordinates(6,33));
        pressurePlates[1] = new PressurePlate(this, new DiscreteCoordinates(9,25));
        for (PressurePlate pressurePlate : pressurePlates){
            pressurePlate.enterArea(this, pressurePlate.getCurrentMainCellCoordinates());
        }
        for (int i=0; i<2; i++){
            fireWalls[i] = new FireWall(this, Orientation.LEFT, new DiscreteCoordinates(6, 35+i), new Not(pressurePlates[0]));
            fireWalls[i].enterArea(this, fireWalls[i].getCurrentMainCellCoordinates());
            walls.add(fireWalls[i]);
            waterWalls[i] = new WaterWall(this, Orientation.LEFT, new DiscreteCoordinates(4, 35+i), Logic.TRUE);
            waterWalls[i].enterArea(this, waterWalls[i].getCurrentMainCellCoordinates());
            walls.add(waterWalls[i]);
        }
        for (int i=0; i<2; i++){
            fireWalls[i] = new FireWall(this, Orientation.DOWN, new DiscreteCoordinates(2+i,34), Logic.TRUE);
            fireWalls[i].enterArea(this, fireWalls[i].getCurrentMainCellCoordinates());
            walls.add(fireWalls[i]);

            waterWalls[i] = new WaterWall(this, Orientation.DOWN, new DiscreteCoordinates(5+i,24), Logic.TRUE);
            waterWalls[i].enterArea(this, waterWalls[i].getCurrentMainCellCoordinates());
            walls.add(waterWalls[i]);
        }
        fireWalls[4] = new FireWall(this, Orientation.DOWN, new DiscreteCoordinates(8, 21), new Not(pressurePlates[1]));
        fireWalls[4].enterArea(this, fireWalls[4].getCurrentMainCellCoordinates());
        walls.add(fireWalls[4]);

        fireWalls[5] = new FireWall(this, Orientation.DOWN, new DiscreteCoordinates(13,4), Logic.TRUE);
        fireWalls[5].enterArea(this, fireWalls[5].getCurrentMainCellCoordinates());
        walls.add(fireWalls[5]);

        waterWalls[4] = new WaterWall(this, Orientation.DOWN, new DiscreteCoordinates(8,4), Logic.TRUE);
        waterWalls[4].enterArea(this, waterWalls[4].getCurrentMainCellCoordinates());
        walls.add(waterWalls[4]);

        bomb = new Explosif(this,new DiscreteCoordinates(6,25));
        bomb.enterArea(this,bomb.getCurrentMainCellCoordinates());



        hellSkulls[0] = new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12, 33));
        hellSkulls[1] = new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12, 31));
        hellSkulls[2] = new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12, 29));
        hellSkulls[3] = new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12, 27));
        hellSkulls[4] = new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12, 25));
        //J'ai enlevé un des Hellskull pour que ce soit plus stylé
        hellSkulls[5] = new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10, 32));
        hellSkulls[6] = new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10, 30));
        hellSkulls[7] = new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10, 28));
        hellSkulls[8] = new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10, 26));
        for (HellSkull hellSkull : hellSkulls) {
            hellSkull.enterArea(this,hellSkull.getCurrentMainCellCoordinates());
        }

        bombFoes[0] =new BombFoe(this, new DiscreteCoordinates(5, 15));
        bombFoes[1] =new BombFoe(this, new DiscreteCoordinates(6, 17));
        bombFoes[2] =new BombFoe(this, new DiscreteCoordinates(10, 17));
        bombFoes[3] =new BombFoe(this, new DiscreteCoordinates(5, 14));

        for (BombFoe bombFoe : bombFoes) {
            bombFoe.enterArea(this, bombFoe.getCurrentMainCellCoordinates());
            bombFoes2.add(bombFoe);

        }

        staffs[0] = new Staff(this, new DiscreteCoordinates(8, 2), true);
        staffs[1] = new Staff(this, new DiscreteCoordinates(13, 2), false);
        for (Staff staff : staffs) {
            staff.enterArea(this,staff.getCurrentMainCellCoordinates());
            Staffs.add(staff);
        }


    }

    public ArrayList<ICoopCollectable> getCollectables() {
        return collectables;
    }

    @Override
    public ArrayList<ElementalWall> getWalls() { return walls;}

    @Override
    public Explosif getBombs() {return bomb;}

    @Override
    public List<BombFoe> getBombFoes() {return bombFoes2;}

    @Override
    public List<Staff> getStaffs() { return Staffs;}









}

