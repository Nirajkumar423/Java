class StaticIm {
    static int c = 100;
    int d = 200;
    public static void main(String[] args) {
        StaticIm si = new StaticIm();

        System.out.println(sum(c, si.d));
        System.out.println(si.callDiff(5, 6));
    }

    public static int sum(int a, int b) {
        return (a+b);
    }

    public int diff(int a, int b) {
        return (a-b);
    }

    public int callDiff(int a, int b) {
        int d = diff(a, b);
        return d;
    }
}