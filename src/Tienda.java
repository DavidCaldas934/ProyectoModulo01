import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;
import java.util.Comparator;

public class Tienda {
    private List<Producto> productos = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public Tienda() {
        productos.add(new Producto(1, "Arroz", 5.5, 20));
        productos.add(new Producto(2, "Azúcar", 4.2, 15));
        productos.add(new Producto(3, "Aceite", 12.0, 10));
        productos.add(new Producto(4, "Leche", 3.8, 25));
    }

    // Mostrar productos ordenados con tabla alineada
    public void ver() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en stock.");
        } else {
            Collections.sort(productos, Comparator.comparingInt(Producto::getCodigo));
            System.out.println("\nCódigo  Nombre\t\tPrecio\tStock");
            System.out.println("=========================================");
            for (Producto p : productos) {
                System.out.printf("%-6d  %-10s  S/ %-6.2f  %-5d%n",
                        p.getCodigo(), p.getNombre(), p.getPrecio(), p.getStock());
            }
        }
    }

    // Agregar producto
    public void agregar(Producto p) {
        productos.add(p);
        System.out.println("\nProducto agregado correctamente.");
    }

    // Eliminar producto
    public void eliminar(int codigo) {
        Producto encontrado = null;
        for (Producto p : productos) {
            if (p.getCodigo() == codigo) {
                encontrado = p;
                break;
            }
        }
        if (encontrado != null) {
            productos.remove(encontrado);
            System.out.println("\nProducto eliminado.");
        } else {
            System.out.println("\nCódigo no encontrado.");
        }
    }

    // Modificar producto
    public void modificar(int codigo, String nombre, double precio, int stock) {
        for (Producto p : productos) {
            if (p.getCodigo() == codigo) {
                p.setNombre(nombre);
                p.setPrecio(precio);
                p.setStock(stock);
                System.out.println("\nProducto modificado correctamente.");
                return;
            }
        }
        System.out.println("\nCódigo no encontrado.");
    }

    // Venta de productos
    public void vender(Cliente cliente) {
        List<Producto> carrito = new ArrayList<>();
        List<Integer> cantidades = new ArrayList<>();
        double total = 0;
        String respuesta = "S";

        while (respuesta.equalsIgnoreCase("S")) {
            ver();

            // Validar código del producto
            int codigo;
            while (true) {
                System.out.print("\nIngrese el código del producto a comprar: ");
                if (sc.hasNextInt()) {
                    codigo = sc.nextInt();
                    sc.nextLine();
                    break;
                } else {
                    System.out.println("Código inválido, debe ser un número.");
                    sc.nextLine();
                }
            }

            Producto seleccionado = null;
            for (Producto p : productos) {
                if (p.getCodigo() == codigo) {
                    seleccionado = p;
                    break;
                }
            }

            if (seleccionado != null) {
                System.out.print("Ingrese la cantidad: ");
                int cantidad = sc.nextInt();
                sc.nextLine();

                if (cantidad <= seleccionado.getStock()) {
                    carrito.add(seleccionado);
                    cantidades.add(cantidad);
                    double subtotal = seleccionado.getPrecio() * cantidad;
                    total += subtotal;
                    seleccionado.setStock(seleccionado.getStock() - cantidad);
                    System.out.println("Producto agregado al carrito.\n");
                } else {
                    System.out.println("Stock insuficiente.\n");
                }
            } else {
                System.out.println("Código no encontrado.\n");
            }

            System.out.print("¿Desea comprar otro producto? (S/N): ");
            respuesta = sc.nextLine();
        }

        // Aplicar descuento si total >= 50
        double descuentoTotal = 0;
        if (total >= 50) {
            descuentoTotal = total * 0.10;
        }
        double totalFinal = total - descuentoTotal;

        // Mostrar resumen final
        System.out.println("\n=== Resumen de compra ===");
        System.out.printf("%-10s %-10s %-15s %-10s%n", "Producto", "Cantidad", "Precio Unitario", "Subtotal");
        System.out.println("------------------------------------------------------");
        for (int i = 0; i < carrito.size(); i++) {
            Producto p = carrito.get(i);
            int cantidad = cantidades.get(i);
            double subtotal = p.getPrecio() * cantidad;
            System.out.printf("%-10s %-10d S/ %-12.2f S/ %-10.2f%n",
                    p.getNombre(), cantidad, p.getPrecio(), subtotal);
        }
        System.out.println("------------------------------------------------------");
        System.out.println("Cliente: " + cliente.getNombre() + " | DNI: " + cliente.getDni());
        System.out.printf("Subtotal: S/ %.2f%n", total);
        System.out.printf("Descuento aplicado: S/ %.2f%n", descuentoTotal);
        System.out.printf("Total a pagar: S/ %.2f%n", totalFinal);
        System.out.println("==============================\n");
        System.out.println("Gracias por su compra. Saliendo del sistema...");
        System.exit(0); // Salida automática
    }
}
