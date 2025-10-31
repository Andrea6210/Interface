public class Triangolo implements Forma {


    int base;
    int altezza;

    public Triangolo(int base, int altezza){
        this.base=base;
        this.altezza=altezza;


    }
    public int getBase(){
        return base;
    }
    public int getAltezza(){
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
        area = (base*altezza)/2;
        System.out.println("Area3: "+area);
        return area;
    }
}


