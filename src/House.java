public class House {
    protected boolean garage;
    protected String roof;
    protected int floors;

    @Override
    public String toString() {
        return "House{" +
                "garage=" + garage +
                ", roof='" + roof + '\'' +
                ", floors=" + floors +
                '}';
    }
}
