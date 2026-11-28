import java.util.ArrayList;
import java.util.List;

// 1. Interfaz del Observador
interface ObservadorStock {
    void notificarStockBajo(String nombreProducto, int stockActual, int umbralMinimo);
}

// 2. Interfaz del Sujeto
interface SujetoProducto {
    void registrarObservador(ObservadorStock o);
    void desvincularObservador(ObservadorStock o);
    void notificarObservadores();
}

// 3. Sujeto Concreto
class Producto implements SujetoProducto {
    private String nombre;
    private int stockActual;
    private int umbralMinimo;
    private List<ObservadorStock> observadores;

    public Producto(String nombre, int stockInicial, int umbralMinimo) {
        this.nombre = nombre;
        this.stockActual = stockInicial;
        this.umbralMinimo = umbralMinimo;
        this.observadores = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public int getStockActual() {
        return stockActual;
    }

    @Override
    public void registrarObservador(ObservadorStock o) {
        observadores.add(o);
        System.out.println("[SISTEMA] Departamento suscrito a alertas de stock.");
    }

    @Override
    public void desvincularObservador(ObservadorStock o) {
        observadores.remove(o);
        System.out.println("[SISTEMA] Departamento desvinculado de alertas.");
    }

    @Override
    public void notificarObservadores() {
        for (ObservadorStock o : observadores) {
            o.notificarStockBajo(nombre, stockActual, umbralMinimo);
        }
    }

    // Operacion de venta simulada que evalua la regla de negocio condicional
    public void vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("[ERROR] La cantidad a vender debe ser mayor a cero.");
            return;
        }
        if (cantidad > stockActual) {
            System.out.println("[ERROR] Stock insuficiente para realizar la venta de " + cantidad + " unidades.");
            return;
        }
        this.stockActual -= cantidad;
        System.out.println("\n[VENTA] Se vendieron " + cantidad + " unidades de '" + nombre + "'. Stock restante: " + stockActual);

        // Verificacion condicional del umbral minimo
        if (stockActual <= umbralMinimo) {
            System.out.println("[ALERTA CRITICA] El stock cayo por debajo del umbral minimo (" + umbralMinimo + " unidades). Notificando...");
            notificarObservadores();
        } else {
            System.out.println("[STOCK OK] El inventario actual supera el umbral minimo.");
        }
    }
}

// 4. Observadores Concretos
class DepartamentoCompras implements ObservadorStock {
    @Override
    public void notificarStockBajo(String nombreProducto, int stockActual, int umbralMinimo) {
        System.out.println("[DEPARTAMENTO COMPRAS] Generando orden automatica de reabastecimiento para: " + nombreProducto + " (Quedan: " + stockActual + " unidades)");
    }
}

class DepartamentoMarketing implements ObservadorStock {
    @Override
    public void notificarStockBajo(String nombreProducto, int stockActual, int umbralMinimo) {
        System.out.println("[DEPARTAMENTO MARKETING] Activando campana de promocion por ultimas unidades de: " + nombreProducto);
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("      ALERTAS DE STOCK BAJO - PATRON OBSERVER      ");
        System.out.println("==================================================\n");

        // Crear producto con stock 15 y umbral minimo 5
        Producto laptop = new Producto("Laptop Gamer Pro", 15, 5);

        ObservadorStock compras = new DepartamentoCompras();
        ObservadorStock marketing = new DepartamentoMarketing();

        System.out.println("--- Registrando departamentos oyentes ---");
        laptop.registrarObservador(compras);
        laptop.registrarObservador(marketing);

        // Venta 1: 5 unidades (Quedan 10 -> Stock OK)
        laptop.vender(5);

        // Venta 2: 6 unidades (Quedan 4 -> Stock bajo, dispara notificaciones)
        laptop.vender(6);

        // Venta 3: 2 unidades (Quedan 2 -> Sigue en stock bajo, dispara notificaciones)
        laptop.vender(2);
    }
}