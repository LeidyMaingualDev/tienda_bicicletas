import java.util.List;
import java.util.Scanner;

import model.Bicicleta;
import repository.BicicletaRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BicicletaRepository bicicletaRepository = new BicicletaRepository();
        boolean salir = false;
        double totalCompras = 0; 

        while (!salir) {
            System.out.println("\n=====  MENÚ TIENDA DE BICICLETAS =====");
            System.out.println("1. Agregar stock de bicicletas");
            System.out.println("2. Listar stock de bicicletas");
            System.out.println("3. Buscar bicicleta por ID");
            System.out.println("4. Buscar bicicleta por marca");
            System.out.println("5. Eliminar stock de bicicletas por ID");
            System.out.println("6. Mostrar total de compras");
            System.out.println("7. Comprar bicicleta");
            System.out.println("8. Salir");
            System.out.print("Elija una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese la marca: ");
                    String marca = scanner.nextLine();
                    System.out.print("Ingrese el precio: ");
                    long precio = scanner.nextLong();
                    System.out.print("Ingrese la cantidad disponible: ");
                    int disponibles = scanner.nextInt();
                    scanner.nextLine();
                    Bicicleta bicicleta = new Bicicleta(marca, precio, disponibles);
                    bicicletaRepository.insertarStock(bicicleta);
                }

                case 2 -> {
                    List<Bicicleta> bicicletas = bicicletaRepository.listarBicicletas();
                    if (bicicletas.isEmpty()) {
                        System.out.println("No hay bicicletas registradas.");
                    } else {
                        System.out.println("\n--- LISTA DE BICICLETAS ---");
                        for (Bicicleta b : bicicletas) {
                            System.out.println("ID: " + b.getId() +
                                    " | Marca: " + b.getMarca() +
                                    " | Precio: $" + b.getPrecio() +
                                    " | Disponibles: " + b.getDisponibles());
                        }
                    }
                }

                case 3 -> {
                    System.out.print("Ingrese el ID: ");
                    int id = scanner.nextInt();
                    Bicicleta b = bicicletaRepository.consultarStockPorId(id);
                    if (b != null) {
                        System.out.println("Bicicleta encontrada:");
                        System.out.println("Marca: " + b.getMarca());
                        System.out.println("Precio: $" + b.getPrecio());
                        System.out.println("Disponibles: " + b.getDisponibles());
                    } else {
                        System.out.println("No existe bicicleta con ese ID.");
                    }
                }

                case 4 -> {
                    System.out.print("Ingrese la marca: ");
                    String marca = scanner.nextLine();
                    List<Bicicleta> bicicletas = bicicletaRepository.consultarStockPorMarca(marca);
                    if (bicicletas.isEmpty()) {
                        System.out.println("No se encontraron bicicletas de esa marca.");
                    } else {
                        System.out.println("\nBicicletas encontradas:");
                        for (Bicicleta b : bicicletas) {
                            System.out.println("ID: " + b.getId() +
                                    " | Marca: " + b.getMarca() +
                                    " | Precio: $" + b.getPrecio() +
                                    " | Disponibles: " + b.getDisponibles());
                        }
                    }
                }

                case 5 -> {
                    System.out.print("Ingrese el ID a eliminar: ");
                    int id = scanner.nextInt();
                    bicicletaRepository.eliminarStockPorId(id);
                }

                case 6 -> {
                    System.out.println("Total acumulado de compras: $" + totalCompras);
                }

                case 7 -> {
                    System.out.print("Ingrese el ID de la bicicleta a comprar: ");
                    int id = scanner.nextInt();
                    Bicicleta b = bicicletaRepository.consultarStockPorId(id);
                    if (b == null) {
                        System.out.println("Bicicleta no encontrada.");
                        break;
                    }

                    System.out.println("Marca: " + b.getMarca() +
                            " | Precio: $" + b.getPrecio() +
                            " | Disponibles: " + b.getDisponibles());
                    System.out.print("¿Cuántas desea comprar?: ");
                    int cantidad = scanner.nextInt();

                    if (cantidad <= 0) {
                        System.out.println("Cantidad inválida.");
                    } else if (cantidad > b.getDisponibles()) {
                        System.out.println("No hay suficiente stock disponible.");
                    } else {
                        long total = cantidad * b.getPrecio();
                        totalCompras += total;
                        int nuevoStock = b.getDisponibles() - cantidad;
                        bicicletaRepository.actualizarStock(b.getId(), nuevoStock);
                        System.out.println("Compra realizada. Total: $" + total);
                        System.out.println("Nuevo stock disponible: " + nuevoStock);
                    }
                }

                case 8 -> {
                    salir = true;
                    System.out.println("¡Gracias por su compra!");
                }

                default -> System.out.println("Opción no válida, intente de nuevo.");
            }
        }

        scanner.close();
    }
}
