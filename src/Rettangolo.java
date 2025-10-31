public class Rettangolo implements Forma {

    int base;
    int altezza;

    public Rettangolo(int base, int altezza) {
        this.base=base;
        this.altezza=altezza;

    }

    public int getBase() {
        return base;
    }

    public int getAltezza() {
        return altezza;
    }

    public void setAltezza(int altezza) {
        this.altezza = altezza;
    }

    public void setBase(int base) {
        this.base = base;
    }

    @Override
    public int calcolaArea() {
        int area;
        area = base * altezza;
        System.out.println("Area2: " + area);
        return area;
    }
}


