package POO.EjercicioBodega;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    private static void agregar(Bodega<Articulo> bodega, Scanner s) {
        System.out.print("Introduce el id: ");
        String id = s.nextLine().trim();
        System.out.print("Introduce el nombre: ");
        String nombre = s.nextLine().trim();
        System.out.print("Introduce el código de barras: ");
        String codigo = s.nextLine().trim();
        double precio = leerDouble(s, "Introduce el precio: ");
        int existencias = leerInt(s, "Introduce las existencias: ");

        Articulo a = new Articulo(id, nombre, codigo, precio, existencias);
        bodega.addElement(a);
        System.out.println("Artículo agregado: " + nombre);
    }


    private static void editar(Bodega<Articulo> bodega, Scanner s) {
        System.out.print("Introduce el nombre del artículo a editar: ");
        String nombre = s.nextLine().trim();
        Optional<Articulo> opt = bodega.getElements().stream().filter(a -> a.getId().equals(nombre)).findFirst();

        if (!opt.isPresent()) {
            System.out.println("No encontrado.");
            return;
        }

        Articulo a = opt.get();
        System.out.println("Editar artículo (deja vacío para conservar el valor actual).");

        System.out.println("Id actual: " + a.getId());
        System.out.print("Nuevo Id: ");
        String id = s.nextLine();
        if (!id.isBlank()) a.setNombre(id.trim());

        System.out.println("Código de barras actual: " + a.getCodigoDeBarras());
        System.out.print("Nuevo código de barras: ");
        String codigo = s.nextLine();
        if (!codigo.isBlank()) a.setCodigoDeBarras(codigo.trim());

        System.out.println("Precio actual: " + a.getPrecio());
        System.out.print("Nuevo precio: ");
        String precioStr = s.nextLine();
        if (!precioStr.isBlank()) {
            try {
                double p = Double.parseDouble(precioStr.trim());
                a.setPrecio(p);
            } catch (NumberFormatException e) {
                System.out.println("Precio no válido, se conservará el anterior.");
            }
        }

        System.out.println("Existencias actuales: " + a.getExistencias());
        System.out.print("Nuevas existencias: ");
        String existStr = s.nextLine();
        if (!existStr.isBlank()) {
            try {
                int ex = Integer.parseInt(existStr.trim());
                a.setExistencias(ex);
            } catch (NumberFormatException e) {
                System.out.println("Existencias no válidas, se conserva el anterior.");
            }
        }

        System.out.println("Edición completada. Valores actuales:");
        System.out.println(a);
    }

    // Buscar por Código de Barras (exacto)
    private static void buscarPorBarras(Bodega<Articulo> bodega, Scanner s) {
        System.out.print("Introduce el código de barras a buscar: ");
        String codigoBarras = s.nextLine().trim();
        Optional<Articulo> opt = bodega.getElements()
            .stream()
            .filter(a -> a.getCodigoDeBarras().equals(codigoBarras))
            .findFirst();

        if (opt.isPresent()) {
            System.out.println("Artículo encontrado:");
            System.out.println(opt.get());
        } else {
            System.out.println("No se encontró artículo con el código de barras: " + codigoBarras);
        }
    }


    // Eliminar por nombre (elimina todos los que coincidan exactamente o puedes usar contains si prefieres)

    private static void eliminarPorNombre(Bodega<Articulo> bodega, Scanner s) {
        System.out.print("Introduce el nombre exacto del artículo a eliminar: ");
        String nombreRemove = s.nextLine().trim();
        boolean removed = bodega.removeIf(a -> a.getNombre().equalsIgnoreCase(nombreRemove));
        if (removed) {
            System.out.println("Artículo(s) '" + nombreRemove + "' eliminado(s).");
        } else {
            System.out.println("No se encontró ningún artículo con ese nombre.");
        }
    }


    // Buscar por nombre (subcadena, case-insensitive)
    private static void buscarPorNombre(Bodega<Articulo> bodega, Scanner s) {
        System.out.print("Introduce el nombre (o parte) a buscar: ");
        String q = s.nextLine().trim().toLowerCase();
        List<Articulo> resultados = bodega.getElements()
            .stream()
            .filter(a -> a.getNombre().toLowerCase().contains(q))
            .collect(Collectors.toList());

        if (resultados.isEmpty()) {
            System.out.println("No se encontró ningún artículo con ese nombre.");
        } else {
            System.out.println("Resultados:");
            resultados.forEach(a -> {
                System.out.println("-----");
                System.out.println(a);
            });
        }
    }

    private static void listar(Bodega<Articulo> bodega) {
        List<Articulo> lista = bodega.getElements();
        if (lista.isEmpty()) {
            System.out.println("No hay artículos.");
            return;
        }
        System.out.println("\nArtículos disponibles:");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("\n--- Artículo " + (i + 1) + " ---");
            System.out.println(lista.get(i).toString());
        }
    }

    // Buscar por ID (exacto)
    private static void buscarPorId(Bodega<Articulo> bodega, Scanner s) {
        System.out.print("Introduce el ID a buscar: ");
        String id = s.nextLine().trim();
        Optional<Articulo> opt = bodega.getElements()
            .stream()
            .filter(a -> a.getId().equals(id))
            .findFirst();

        if (opt.isPresent()) {
            System.out.println("Artículo encontrado:");
            System.out.println(opt.get());
        } else {
            System.out.println("No se encontró artículo con ID " + id);
        }
    }


    // helpers para leer números de forma segura (lee líneas y parsea)
    private static double leerDouble(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = s.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Valor no válido. Intenta de nuevo.");
            }
        }
    }
    private static int leerInt(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = s.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Valor no válido. Intenta de nuevo.");
            }
        }
    }

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        Bodega<Articulo> bodega = new Bodega<>();

        Articulo botas = new Articulo("Botas", "54", "45", 45, 2);
        bodega.addElement(botas);


        boolean running = true;
        while (running) {
            System.out.println("\n--- MENÚ BODEGA ---");
            System.out.println("1) Agregar un artículo");
            System.out.println("2) Editar datos de un artículo");
            System.out.println("3) Buscar por código de barras");
            System.out.println("4) Eliminar un artículo (por nombre)");
            System.out.println("5) Buscar artículos (por nombre)");
            System.out.println("6) Mostrar la lista de artículos disponibles");
            System.out.println("7) Buscar artículos (por Id)");
            System.out.println("8) Salir");
            System.out.print("Elige una opción: ");
            String opt = s.nextLine().trim();

            switch (opt) {
                case "1":
                    agregar(bodega, s);
                    break;
                case "2":
                    editar(bodega, s);
                    break;
                case "3":
                    buscarPorBarras(bodega, s);
                    break;
                case "4":
                    eliminarPorNombre(bodega, s);
                    break;
                case "5":
                    buscarPorNombre(bodega, s);
                    break;
                case "6":
                    listar(bodega);
                    break;
                case "7":
                    buscarPorId(bodega, s);
                    break;
                case "8":
                    running = false;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }

        System.out.println("Saliendo...");
        /* 
        Agregar nuevo artículo

        System.out.println("Introduce el nombre del artículo que deseas agregar: ");
        String nombre = s.nextLine();
        System.out.println("Introduce el id del artículo que deseas agregar: ");
        String id = s.nextLine();
        System.out.println("Introduce el código de barras del artículo que deseas agregar: ");
        String codigoBarras = s.nextLine();
        System.out.println("Introduce el precio del artículo que deseas agregar: ");
        Double precio = s.nextDouble();
        System.out.println("Introduce la cantidad de existencias del artículo que deseas agregar: ");
        int existencias = s.nextInt();
        s.nextLine();

        Articulo articulo = new Articulo(id, nombre, codigoBarras, precio, existencias);
        bodega.addElement(articulo);

        System.out.println("Artículo " + articulo.getNombre() + " agregado exitosamente.");
        System.out.println(bodega.getElements().stream().map(x-> "Nombre: "+ x.getNombre() 
        +"\nId: "+ x.getId() +"\nCódigo de Barras: "+ x.getCodigoDeBarras() 
        +"\nPrecio: "+ x.getPrecio() +"\nExistencias: "+ x.getExistencias()).toList());

        

        Eliminar artículo

        System.out.println("Introduce el nombre del artículo que deseas eliminar: ");

        String nombreRemove = s.nextLine();
        bodega.removeIf(a -> a.getNombre().equals(nombreRemove));

        System.out.println("Artículo " + nombreRemove + " eliminado exitosamente.");
        System.out.println(bodega.getElements().stream().map(x-> "Nombre: "+ x.getNombre() 
        +"\nId: "+ x.getId() +"\nCódigo de Barras: "+ x.getCodigoDeBarras() 
        +"\nPrecio: "+ x.getPrecio() +"\nExistencias: "+ x.getExistencias() + "\n").toList());
        */
        

        /*

        Buscar por nombre 

        System.out.println("Introduce el nombre del artículo que deseas buscar: ");

        String nombreFind = s.nextLine();

        boolean findByName = herramientas.getNombre().equals(nombreFind);
        if (findByName){
            System.out.println(bodega.getElements().stream().filter(e -> e.equals(nombreFind)));
        }
        */
        /* 

        List<String> findByName = bodega.getElements().stream().filter(e -> e.equals(nombreFind)).toList();
        System.out.println("Estos son los elementos que coinciden con tu búsqueda: " + findByName);
        */
    }
}
