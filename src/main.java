import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Tienda tienda = new Tienda();
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("\n1. Administrador");
            System.out.println("2. Cliente");
            System.out.println("0. Salir");
            System.out.print("\nElija una opción: ");
            int tipoUsuario = sc.nextInt();
            sc.nextLine();

            if (tipoUsuario == 1) {
                // LOGIN SIMPLE ADMIN
                System.out.print("\nIngrese usuario: ");
                String user = sc.nextLine();
                System.out.print("Ingrese contraseña: ");
                String pass = sc.nextLine();

                if (user.equals("admin") && pass.equals("admin123")) {
                    System.out.println("\nIngreso como administrador exitoso.");
                    boolean adminActivo = true;
                    while (adminActivo) {
                        System.out.println("\n=== MENÚ ADMINISTRADOR ===");
                        System.out.println("\n1. Ver productos");
                        System.out.println("2. Agregar producto");
                        System.out.println("3. Eliminar producto");
                        System.out.println("4. Modificar producto");
                        //System.out.println("5. Simular venta de producto");
                        System.out.println("0. Volver al menú principal");
                        System.out.print("\nElija una opción: ");
                        int opc = sc.nextInt();
                        sc.nextLine();

                        switch (opc) {
                            case 1:
                                tienda.ver();
                                break;
                            case 2:
                                // Validar código como número
                                int codigo;
                                while (true) {
                                    System.out.print("\nCódigo: ");
                                    if (sc.hasNextInt()) {
                                        codigo = sc.nextInt();
                                        sc.nextLine();
                                        break;
                                    } else {
                                        System.out.println("Código inválido, debe ser un número.");
                                        sc.nextLine();
                                    }
                                }
                                System.out.print("Nombre: ");
                                String nombre = sc.nextLine();
                                System.out.print("Precio: ");
                                double precio = sc.nextDouble();
                                System.out.print("Stock: ");
                                int stock = sc.nextInt();
                                sc.nextLine();
                                tienda.agregar(new Producto(codigo, nombre, precio, stock));
                                break;
                            case 3:
                                int codEliminar;
                                while (true) {
                                    System.out.print("\nIngrese código del producto a eliminar: ");
                                    if (sc.hasNextInt()) {
                                        codEliminar = sc.nextInt();
                                        sc.nextLine();
                                        break;
                                    } else {
                                        System.out.println("Código inválido, debe ser un número.");
                                        sc.nextLine();
                                    }
                                }
                                tienda.eliminar(codEliminar);
                                break;
                            case 4:
                                int codMod;
                                while (true) {
                                    System.out.print("\nIngrese código a modificar: ");
                                    if (sc.hasNextInt()) {
                                        codMod = sc.nextInt();
                                        sc.nextLine();
                                        break;
                                    } else {
                                        System.out.println("Código inválido, debe ser un número.");
                                        sc.nextLine();
                                    }
                                }
                                System.out.print("Nuevo nombre: ");
                                String nuevoNombre = sc.nextLine();
                                System.out.print("Nuevo precio: ");
                                double nuevoPrecio = sc.nextDouble();
                                System.out.print("Nuevo stock: ");
                                int nuevoStock = sc.nextInt();
                                sc.nextLine();
                                tienda.modificar(codMod, nuevoNombre, nuevoPrecio, nuevoStock);
                                break;
                            /*case 5:
                                // Validar nombre solo texto
                                String nombreC;
                                while (true) {
                                    System.out.print("Nombre cliente: ");
                                    nombreC = sc.nextLine();
                                    if (nombreC.matches("[a-zA-Z\\s]+") && nombreC.length() >= 2) break;
                                    System.out.println("Nombre inválido, solo letras y espacios.");
                                }

                                // Validar DNI 8 dígitos
                                String dniC;
                                while (true) {
                                    System.out.print("DNI: ");
                                    dniC = sc.nextLine();
                                    if (dniC.matches("\\d{8}")) break;
                                    System.out.println("DNI inválido, debe tener 8 dígitos.");
                                }

                                Cliente clienteVenta = new Cliente(nombreC, dniC);
                                tienda.vender(clienteVenta);
                                break;*/
                            case 0:
                                adminActivo = false;
                                break;
                            default:
                                System.out.println("Opción inválida.");
                        }
                    }
                } else {
                    System.out.println("Usuario o contraseña incorrectos. Volviendo al menú principal.\n");
                }

            } else if (tipoUsuario == 2) {
                // CLIENTE
                String nombreCliente;
                while (true) {
                    System.out.print("\nIngrese su nombre: ");
                    nombreCliente = sc.nextLine();
                    if (nombreCliente.matches("[a-zA-Z\\s]+") && nombreCliente.length() >= 2) break;
                    System.out.println("Nombre inválido, solo letras y espacios.");
                }

                String dniCliente;
                while (true) {
                    System.out.print("Ingrese su DNI (8 dígitos): ");
                    dniCliente = sc.nextLine();
                    if (dniCliente.matches("\\d{8}")) break;
                    System.out.println("DNI inválido, debe tener 8 dígitos.");
                }

                Cliente cliente = new Cliente(nombreCliente, dniCliente);
                System.out.println("\nPRODUCTOS EN STOCK");
                tienda.vender(cliente);
            } else if (tipoUsuario == 0) {
                continuar = false;
                System.out.println("Saliendo del sistema...");
            } else {
                System.out.println("Opción inválida.");
            }
        }

        sc.close();
    }
}
//cambiofinal