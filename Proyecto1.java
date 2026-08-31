import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// ==========================================
// EJERCICIO 1: CLASE PERSONA
// ==========================================
class Persona {
    private String nombre;
    private int edad;
    private String documento;

    public Persona(String nombre, int edad, String documento) {
        this.nombre = nombre;
        this.edad = edad;
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void mostrarInformacion() {
        System.out.println("Documento: " + documento + " | Nombre: " + nombre + " | Edad: " + edad);
    }

    public boolean esMayorDeEdad() {
        return this.edad > 18;
    }
}

// ==========================================
// EJERCICIO 2: SISTEMA DE EMPLEADOS
// ==========================================
abstract class Empleado {
    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalario() {
        return salario;
    }

    public abstract double calcularSalario();
}

class EmpleadoTiempoCompleto extends Empleado {
    private long bonificacion;

    public EmpleadoTiempoCompleto(String nombre, double salario, long bonificacion) {
        super(nombre, salario);
        this.bonificacion = bonificacion;
    }

    public long getBonificacion() {
        return bonificacion;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + bonificacion;
    }
}

class EmpleadoPorHoras extends Empleado {
    private int horasTrabajadas;
    private double valorHora;

    public EmpleadoPorHoras(String nombre, int horasTrabajadas, double valorHora) {
        super(nombre, 0);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * valorHora;
    }
}

// ==========================================
// EJERCICIO 3: CALCULADORA
// ==========================================
class Calculadora {

    public double sumar(double a, double b) {
        return a + b;
    }

    public double restar(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Error: No es posible dividir por cero.");
            return 0;
        }
        return a / b;
    }

    public void mostrarResultado(String operacion, double resultado) {
        System.out.println("Operación: " + operacion + " | Resultado: " + resultado);
    }
}

// ==========================================
// CLASE PRINCIPAL (Proyecto1)
// ==========================================
public class Proyecto1 {

    public static void main(String[] args) {
        Random aleatorio = new Random();

        // ----------------------------------------------------
        // PRUEBA EJERCICIO 1
        // ----------------------------------------------------
        System.out.println("----- RESULTADOS EJERCICIO 1 -----");
        List<Persona> personas = new ArrayList<>();
        String[] nombresBase = {"Laura", "Mateo", "Valentina", "Santiago", "Camila", "Daniel", "Sofia", "Alejandro", "Mariana", "Nicolas"};

        for (int i = 0; i < 10; i++) {
            String nom = nombresBase[i];
            int ed = aleatorio.nextInt(35) + 10;
            String doc = "109" + (1000 + i);
            personas.add(new Persona(nom, ed, doc));
        }

        for (Persona p : personas) {
            if (p.esMayorDeEdad()) {
                System.out.println("Nombre: " + p.getNombre() + " Es mayor de edad");
            } else {
                System.out.println("Nombre: " + p.getNombre() + " No es mayor de edad");
            }
        }

        // ----------------------------------------------------
        // PRUEBA EJERCICIO 2
        // ----------------------------------------------------
        System.out.println("\n----- RESULTADOS EJERCICIO 2 -----");
        List<Empleado> nominas = new ArrayList<>();

        for (int idx = 1; idx <= 10; idx++) {
            if (aleatorio.nextBoolean()) {
                nominas.add(new EmpleadoTiempoCompleto("Pepito Perez", 1200000, 200000));
            } else {
                int h = (aleatorio.nextInt(4) + 1) * 10;
                nominas.add(new EmpleadoPorHoras("Pepito Perez", h, 60000));
            }
        }

        int pos = 1;
        for (Empleado e : nominas) {
            if (e instanceof EmpleadoPorHoras) {
                EmpleadoPorHoras eph = (EmpleadoPorHoras) e;
                System.out.printf("Empleado %d: \"%s\", Salario Actual: \"%.0f\", Cantidad horas trabajadas: %d. Valor de la hora: %.0f%n",
                        pos, eph.getNombre(), eph.calcularSalario(), eph.getHorasTrabajadas(), eph.getValorHora());
            } else {
                System.out.printf("Empleado %d: \"%s\", Salario Actual: \"%.0f\"%n",
                        pos, e.getNombre(), e.calcularSalario());
            }
            pos++;
        }

        // ----------------------------------------------------
        // PRUEBA EJERCICIO 3
        // ----------------------------------------------------
        System.out.println("\n----- RESULTADOS EJERCICIO 3 -----");
        Calculadora calc = new Calculadora();
        double x = 20.0;
        double y = 30.0;

        calc.mostrarResultado("Suma", calc.sumar(x, y));
        calc.mostrarResultado("Resta", calc.restar(x, y));
        calc.mostrarResultado("Multiplicación", calc.multiplicar(x, y));
        calc.mostrarResultado("División", calc.dividir(x, y));
    }
}