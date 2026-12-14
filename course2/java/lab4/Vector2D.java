package languages.lab4;

public class Vector2D {
    private double x1, y1;
    private double x2, y2;

    public Vector2D(double x1, double y1, double x2, double y2)
    {
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
    }

    public double getDx()
    {
        return x2 - x1;
    }

    public double getDy()
    {
        return y2 - y1;
    }

    public Vector2D add(Vector2D other)
    {
        double sumDx = this.getDx() + other.getDx();
        double sumDy = this.getDy() + other.getDy();

        return new Vector2D(this.x1, this.y1, this.x1 + sumDx, this.y1 + sumDy);
    }

    public Vector2D multiplyNumber(double num)
    {
        double multDx = this.getDx() * num;
        double multDy = this.getDy() * num;

        return new Vector2D(this.x1, this.y1, this.x1 + multDx, this.y1 + multDy);
    }

    public double multiplyScalar(Vector2D other)
    {
        return this.getDx() * other.getDx() + this.getDy() * other.getDy();
    }

    public double getLength()
    {
        return Math.sqrt(this.getDx() * this.getDx() + this.getDy() * this.getDy());
    }

    @Override
    public String toString() {
        return "(" + x1 + "," + y1 + ") -> (" + x2 + "," +  y2 + ")";
    }

    public static void main(String[] args) {
        Vector2D v1 = new Vector2D(1, 2, 4, 6);
        Vector2D v2 = new Vector2D(5, 1, 7, 4);

        System.out.println("Вектор 1: " + v1);
        System.out.println("Вектор 2: " + v2);

        System.out.println("v1: dx=" + v1.getDx() + ", dy=" + v1.getDy());
        System.out.println("v2: dx=" + v2.getDx() + ", dy=" + v2.getDy());

        Vector2D sum = v1.add(v2);
        System.out.println("Сумма: " + sum);

        System.out.println("Скалярное произведение: " + v1.multiplyScalar(v2));

        Vector2D scaled = v1.multiplyNumber(2);
        System.out.println("v1 * 2: " + scaled);

        System.out.println("Длина v1: " + v1.getLength());
    }
}
