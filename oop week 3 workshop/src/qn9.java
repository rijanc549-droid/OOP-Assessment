class qn9 {
    double l, b, h;

    // Cube
    qn9(double side) {
        l = b = h = side;
    }

    // Cuboid
    qn9(double length, double breadth, double height) {
        l = length;
        b = breadth;
        h = height;
    }

    // Default
    qn9() {
        l = 10;
        b = 8;
        h = 12;
    }

    void getVolume() {
        System.out.println("Volume = " + (l * b * h));
    }

    public static void main(String[] args) {

        qn9 b1 = new qn9();           
        qn9 b2 = new qn9(5);          
        qn9 b3 = new qn9(4, 5, 6);    

        b1.getVolume();
        b2.getVolume();
        b3.getVolume();
    }
}
