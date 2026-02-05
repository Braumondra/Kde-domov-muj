public class HouseBuilder implements IHouseBuilder {
    private House house;

    @Override
    public void reset() {
        house = new House();
    }

    @Override
    public void setFloors(int floors) {
        house.floors = floors;
    }

    @Override
    public void setRoof(String roof) {
        house.roof = roof;
    }

    @Override
    public void setGarage(boolean garage) {
        house.garage = garage;
    }

    public House getResult() {
        return house;
    }
}
