public class Test {

    // Method static foo() original
    public static void foo() {
        System.out.println("Test.foo() dipanggil");
    }

    // Overload foo() dengan parameter berbeda (memenuhi syarat overload)
    public static void foo(int x) {
        System.out.println("Test.foo(int) dipanggil, nilai: " + x);
    }

    // main original - entry point JVM
    public static void main(String[] args) {
        System.out.println("main(String[]) dipanggil");
        Test.foo();
        Test.foo(10);

        // Memanggil versi overload main secara manual
        main(1);
        main("Halo", 2);
    }

    // Overload main dengan 1 parameter int
    public static void main(int x) {
        System.out.println("main(int) dipanggil, nilai: " + x);
    }

    // Overload main dengan String dan int
    public static void main(String s, int x) {
        System.out.println("main(String, int) dipanggil: " + s + ", " + x);
    }
}