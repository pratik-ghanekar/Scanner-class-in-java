package overloading;

public class test {

    int show(int a) {
        return a;
    }

    double show(int a) {  
        return a;
    }

    public static void main(String[] args) {
        test d = new test();
        d.show(10);
        d.show(1);
    }
}
