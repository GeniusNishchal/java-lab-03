import java.util.Scanner;

class Plastic2D {
    double length, width;

    Plastic2D(double l, double w) {
        length = l;
        width = w;
    }

    double cost() {
        double area = length * width;
        return area * 40;   // Rs 40 per sq ft
    }
}

class Plastic3D extends Plastic2D {
    double height;

    Plastic3D(double l, double w, double h) {
        super(l, w);
        height = h;
    }

    double cost() {
        double volume = length * width * height;
        return volume * 60;   // Rs 60 per cubic ft
    }
}

public class plastic_cost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length and width for sheet: ");
        double l = sc.nextDouble();
        double w = sc.nextDouble();
        Plastic2D p2 = new Plastic2D(l, w);
        System.out.println("Cost of plastic sheet = Rs " + p2.cost());

        System.out.print("Enter length width height for box: ");
        l = sc.nextDouble();
        w = sc.nextDouble();
        double h = sc.nextDouble();
        Plastic3D p3 = new Plastic3D(l, w, h);
        System.out.println("Cost of plastic box = Rs " + p3.cost());
    }
}