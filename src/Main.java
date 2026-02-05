
public class Main {
    public static void main(String[] args) {
        Director d = new Director();
        HouseBuilder b1 = new HouseBuilder();
        d.buildVilla(b1); System.out.println(b1.getResult());
        ManualBuilder b2 = new ManualBuilder();
        d.buildVilla(b2); System.out.println(b2.getResult());


    }
}