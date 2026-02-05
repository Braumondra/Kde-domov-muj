public class Director {
    public void buildCottage(IHouseBuilder b){
        b.reset();
        b.setFloors(1);
        b.setRoof("sedlová");
        b.setGarage(false);
    }
    public void buildVilla(IHouseBuilder b){
        b.reset();
        b.setFloors(2);
        b.setRoof("plochá");
        b.setGarage(true);
    }
}
