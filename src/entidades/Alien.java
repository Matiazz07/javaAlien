package entidades;

public class Alien {
    // -------------------------------------------------------------
    // ATRIBUTOS PRIVADOS (Encapsulamiento)
    // -------------------------------------------------------------
    private int tamanio;
    private String color;
    private int numeroOjos;
    private int numeroBrazos;
    private int numeroPies;
    private double precioExtremidad;
    private double precioOjo;
    private double precioCuerpo;
    private double precioTotal;

    // -------------------------------------------------------------
    // CONSTRUCTOR
    // -------------------------------------------------------------
    public Alien(int tamanio, String color) {
        this.color = color;

        // Validación y ajuste automático de límites de tamaño (5 a 30 cm)
        if (tamanio < 5) {
            this.tamanio = 5;
        } else if (tamanio > 30) {
            this.tamanio = 30;
        } else {
            this.tamanio = tamanio;
        }

        // Cálculo de precios base según el tamaño final
        this.precioCuerpo = this.tamanio * 0.20;       // 20% del tamaño
        this.precioExtremidad = this.tamanio * 0.10;   // 10% del tamaño
        this.precioOjo = this.tamanio * 0.05;          // 5% del tamaño

        // Inicialización de extremidades y precio total inicial
        this.numeroOjos = 0;
        this.numeroBrazos = 0;
        this.numeroPies = 0;
        this.precioTotal = 0.0;
        
        // Calculamos el precio total inicial (cuerpo base)
        this.calcularPrecioTotal();
    }

    // -------------------------------------------------------------
    // MÉTODOS DE NEGOCIO
    // -------------------------------------------------------------

    /**
     * Agrega brazos validando el límite máximo acumulado de 10 extremidades.
     */
    public boolean agregarBrazos(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        int extremidadesTotales = this.numeroBrazos + this.numeroPies + cantidad;
        if (extremidadesTotales <= 10) {
            this.numeroBrazos += cantidad;
            this.calcularPrecioTotal();
            return true;
        }
        return false;
    }

    /**
     * Agrega piernas/pies validando el límite máximo acumulado de 10 extremidades.
     */
    public boolean agregarPiernas(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        int extremidadesTotales = this.numeroBrazos + this.numeroPies + cantidad;
        if (extremidadesTotales <= 10) {
            this.numeroPies += cantidad;
            this.calcularPrecioTotal();
            return true;
        }
        return false;
    }

    /**
     * Agrega ojos según el rango de tamaño del alien.
     */
    public boolean agregarOjos(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }

        int maxOjosPermitidos;
        if (this.tamanio >= 5 && this.tamanio <= 10) {
            maxOjosPermitidos = 3;
        } else if (this.tamanio > 10 && this.tamanio <= 20) {
            maxOjosPermitidos = 5;
        } else { // 21 a 30 cm
            maxOjosPermitidos = 7;
        }

        if (this.numeroOjos + cantidad <= maxOjosPermitidos) {
            this.numeroOjos += cantidad;
            this.calcularPrecioTotal();
            return true;
        }
        return false;
    }

    /**
     * Calcula la suma del precio del cuerpo + extremidades + ojos.
     */
    public void calcularPrecioTotal() {
        int totalExtremidades = this.numeroBrazos + this.numeroPies;
        this.precioTotal = this.precioCuerpo 
                + (totalExtremidades * this.precioExtremidad) 
                + (this.numeroOjos * this.precioOjo);
    }

    /**
     * Muestra en consola el estado completo del Alien.
     */
    public void imprimir() {
        System.out.println("========================================");
        System.out.println("            DETALLES DEL ALIEN          ");
        System.out.println("========================================");
        System.out.println("Color:             " + this.color);
        System.out.println("Tamaño:            " + this.tamanio + " cm");
        System.out.println("Número de Ojos:    " + this.numeroOjos);
        System.out.println("Número de Brazos:  " + this.numeroBrazos);
        System.out.println("Número de Piernas: " + this.numeroPies);
        System.out.printf("Precio Cuerpo:     $%.2f\n", this.precioCuerpo);
        System.out.printf("Precio Extremidad: $%.2f\n", this.precioExtremidad);
        System.out.printf("Precio Ojo:        $%.2f\n", this.precioOjo);
        System.out.printf("PRECIO TOTAL:      $%.2f\n", this.precioTotal);
        System.out.println("========================================\n");
    }

    // -------------------------------------------------------------
    // MÉTODOS GETTERS (Sin Setters)
    // -------------------------------------------------------------
    public int getTamanio() { return tamanio; }
    public String getColor() { return color; }
    public int getNumeroOjos() { return numeroOjos; }
    public int getNumeroBrazos() { return numeroBrazos; }
    public int getNumeroPies() { return numeroPies; }
    public double getPrecioExtremidad() { return precioExtremidad; }
    public double getPrecioOjo() { return precioOjo; }
    public double getPrecioCuerpo() { return precioCuerpo; }
    public double getPrecioTotal() { return precioTotal; }
}