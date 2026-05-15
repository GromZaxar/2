public class Discriminant {

    public double a;
    public double b;
    public double c;

    public Discriminant(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public String saveFile() {
        double D = Math.pow(b, 2) - 4 * a * c;
        StringBuilder sb = new StringBuilder();
        Debug.debug("Дискриминант: " + D);
        sb.append("D = ").append(D).append("\n");
        if (D < 0) {
            Debug.debug("Корней нет");
            sb.append("Корней нет");
        } else if (D == 0) {
            double x = -b / 2 * a;
            Debug.debug("Один корень: " + x);
            sb.append("Корень: ").append(x).append("\n");
        } else if (D > 0) {
            double x = -b * Math.sqrt(D) / 2 * a;
            double x2 = b * Math.sqrt(D) / 2 * a;
            Debug.debug("Два корня: x1 = " + x + " x2 = " + x2 + "\n");
            sb.append("Первый корень: ").append(x).append("\n");
            sb.append("Второй корень: ").append(x2);
        }
        return sb.toString();
    }
}
