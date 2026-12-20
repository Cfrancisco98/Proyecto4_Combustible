public class Combustible {

    private double distancia;
    private double rendimiento;
    private double precio;
    private double ganancia;

    public Combustible(double distancia, double rendimiento,
                       double precio, double ganancia) {

        setDistancia(distancia);
        setRendimiento(rendimiento);
        setPrecio(precio);
        setGanancia(ganancia);
    }

    public void setDistancia(double distancia) {
        if (distancia <= 0) {
            throw new IllegalArgumentException(
                "La distancia debe ser mayor que cero");
        }
        this.distancia = distancia;
    }

    public void setRendimiento(double rendimiento) {
        if (rendimiento <= 0) {
            throw new IllegalArgumentException(
                "El rendimiento debe ser mayor que cero");
        }
        this.rendimiento = rendimiento;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException(
                "El precio debe ser mayor que cero");
        }
        this.precio = precio;
    }

    public void setGanancia(double ganancia) {
        if (ganancia < 0) {
            throw new IllegalArgumentException(
                "La ganancia no puede ser negativa");
        }
        this.ganancia = ganancia;
    }

    public double calcularLitros() {
        return distancia / rendimiento;
    }

    public double calcularCosto() {
        return calcularLitros() * precio;
    }

    public double calcularTotal() {
        return calcularCosto() * (1 + ganancia / 100);
    }
}