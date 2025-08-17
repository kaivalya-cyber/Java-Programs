// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program demonstrates inheritance by defining a superclass 'Box' and a subclass 'Cuboid', illustrating how object properties and behaviors are inherited and extended.

//Superclass
class Box {
    private double length;
    private double width;
    private double height;
    private double volume;

    // Constructor
    public Box(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
        this.volume = length * width * height; // derived
    }

    // Getters
    public double getLength() { return length; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public double getVolume() { return volume; }

    // Setters (recalculate volume whenever any dimension changes)
    public void setLength(double length) {
        this.length = length;
        this.volume = this.length * this.width * this.height;
    }

    public void setWidth(double width) {
        this.width = width;
        this.volume = this.length * this.width * this.height;
    }

    public void setHeight(double height) {
        this.height = height;
        this.volume = this.length * this.width * this.height;
    }

    @Override
    public String toString() {
        return "Box [Length = " + length + ", Width = " + width + ", Height = " + height + ", Volume = " + volume + "]";
    }
}

// Subclass
class Cuboid extends Box {
    private double side;
    private String color;

    // Constructor calls super()
    public Cuboid(double side, String color) {
        super(side, side, side); // Call Box constructor with side as all dimensions
        this.side = side;
        this.color = color;
    }

    // Getters
    public double getSide() { return side; }
    public String getColor() { return color; }

    // Setters
    public void setSide(double side) {
        this.side = side;
        // Also update Box dimensions and volume
        super.setLength(side);
        super.setWidth(side);
        super.setHeight(side);
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Cuboid [Side = " + side + ", Color = " + color + ", Volume = " + getVolume() + "]";
    }
}

// Main driver class
public class ClientBox {
    public static void main(String[] args) {
        // Create a box
        Box box = new Box(4.0, 5.0, 6.0);
        System.out.println(box.toString());

        // Create a cuboid
        Cuboid cuboid = new Cuboid(3.0, "Red");
        System.out.println(cuboid.toString());
    }
}
