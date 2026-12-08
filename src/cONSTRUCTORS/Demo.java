package cONSTRUCTORS;

class Demo {
    int a;

    Demo(int a) {
        this.a = a; // differentiate instance & local variable
    }

    void display() {
        System.out.println(a);
    }

    public static void main(String[] args) {
        Demo d = new Demo(50);
        d.display();
    }
}
