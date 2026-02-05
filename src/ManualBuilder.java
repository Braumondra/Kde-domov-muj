public class ManualBuilder implements IHouseBuilder{
    private StringBuilder ab;

    public Manual getResult() {
        Manual a = new Manual();
        a.text= ab;
        return a;
    }

    @Override
    public void reset() {
        ab = new StringBuilder();
    }

    @Override
    public void setFloors(int floors) {
        ab.append(floors).append(" floor\n");
    }

    @Override
    public void setRoof(String roof) {
        ab.append(roof).append(" je střecha\n");
    }

    @Override
    public void setGarage(boolean garage) {
        ab.append("Má garage ").append(garage).append("\n");
    }
}
