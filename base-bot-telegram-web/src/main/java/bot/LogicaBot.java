package bot;

public class LogicaBot {

    private final ClienteApi api = new ClienteApi();

    private String[] nombres = new String[30];
    private double[] precios = new double[30];
    private int[] existencias = new int[30];
    private int contador = 0;

    private int opc = 0;
    private boolean activo = true;

    private String nombre = "";
    private double precio = 0.0;
    private int numVenta = -1;

    public String responder(String mensaje) {
        if (mensaje == null) {
            return null;
        }

        String texto = mensaje.trim();

        if (texto.equalsIgnoreCase("cancelar")) {
            limpiar();
            opc = 1;
            activo = true;
            return "Operacion cancelada :) \n\n" + menu();
        }

        if (texto.equalsIgnoreCase("hola") || texto.equalsIgnoreCase("menú") || texto.equalsIgnoreCase("menu")) {
            limpiar();
            opc = 1;
            activo = true;
            return menu();
        }

        if (opc == 0 ) {
            return "Escribe \"hola\" o \"menu\" para ver las opciones :)";
        }

        if (opc == 1) {

            if (texto.equals("1")) {
                if (contador >= 30) {
                    return "El inventario ya esta lleno\n(maximo 30 productos) :(\n\n" + menu();
                }

                opc = 2;
                return "Escribe el nombre del producto :)";
            }

            if (texto.equals("2")) {
                return mostrarInventario() + "\n\n" + menu();
            }

            if (texto.equals("3")) {
                if (contador == 0) {
                    return "El inventario esta vacio :(\n\n" + menu();
                }
                opc = 5;
                return "Escribe el nombre del producto a buscar :)";
            }

            if (texto.equals("4")) {
                if (contador == 0) {
                    return "El inventario esta vacio :(\n\n" + menu();
                }
                opc = 6;
                return "Escribe el nombre del producto a vender :)";
            }

            if (texto.equals("5")) {
                return Reporte() + "\n\n" + menu();
            }

            if (texto.equals("6")) {
                limpiar();
                opc = 0;
                activo = false;
                return "Adios:) Escribe \"hola\" cuando quieras volver ";
            }

            return "Opcion no valida\nEscribe un numero del 1 al 6 :(\n\n" + menu();

        }

        if (opc == 2) {
            nombre = texto;
            opc = 3;
            return "Escribe el precio del producto\n(mayor que 0) :)";
        }

        if (opc == 3) {
            double valor = Double.parseDouble(texto);
            if (valor <= 0) {
                return "El precio debe ser mayor que 0\nIntentalo de nuevo :(";
            }
            precio = valor;
            opc = 4;
            return "Escribe la existencia inicial\n(0 o mayor) :)";
        }

        if (opc == 4) {
            int exis = Integer.parseInt(texto);
            if (exis < 0) {
                return "La existencia no puede ser negativa\nIntentalo de nuevo :(";
            }

            int repetido = buscarMismoPP(nombre, precio);
            String msg;

            if (repetido != -1) {
                existencias[repetido] = existencias[repetido] + exis;
                msg = "Producto existente con mismo precio\nSe sumo la existencia (ahora: "
                        + existencias[repetido] + ") :)";
            } else {
                nombres[contador] = nombre;
                precios[contador] = precio;
                existencias[contador] = exis;
                contador++;
                msg = "Producto agregado correctamente :)";
            }

            limpiar();
            opc = 1;
            return msg + "\n\n" + menu();
        }

        if (opc == 5) {
            String resultado = buscarNombre(texto);
            opc = 1;
            return resultado + "\n\n" + menu();
        }

        if (opc == 6) {
            int pos = buscarProducto(texto);
            if (pos == -1) {
                opc = 1;
                return "Ese producto no existe :(\n\n" + menu();
            }
            numVenta = pos;
            opc = 7;
            return "Cuantas piezas de " + nombres[pos] + " deseas vender? :)";
        }

        if (opc == 7) {
            int cantidad = Integer.parseInt(texto);
            if (cantidad <= 0) {
                return "La cantidad debe ser mayor que 0\nIntentalo de nuevo :(";
            }

            if (cantidad > existencias[numVenta]) {
                int disponibles = existencias[numVenta];
                String prod = nombres[numVenta];
                limpiar();
                opc = 1;
                return "==venta==\nNo hay suficiente existencia\nSolo quedan " + disponibles + " de " + prod + " :(\n\n" + menu();
            }

            existencias[numVenta] = existencias[numVenta] - cantidad;
            int restantes = existencias[numVenta];
            String prod = nombres[numVenta];
            limpiar();
            opc = 1;
            return "==Venta==\nVenta realizada\n Quedan " + restantes + " de " + prod + " :)\n\n" + menu();
        }

        return menu();
    }

    private int buscarMismoPP(String nombre, double precio) {
        for (int i = 0; i < contador; i++) {
            if (nombres[i].equalsIgnoreCase(nombre) && precios[i] == precio) {
                return i;
            }
        }
        return -1;
    }

    private String buscarNombre(String nombreBuscado) {
        String encontrados = "";
        int num = 0;

        for (int i = 0; i < contador; i++) {
            if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
                num++;
                encontrados = encontrados + num + ". Producto: " + nombres[i]
                        + " | Precio: $" + precios[i]
                        + " | Existencia: " + existencias[i] + "\n";
            }
        }

        if (num == 0) {
            return "Ese producto no esta registrado :(";
        }

        return "==Buscar producto==\nResultados para \"" + nombreBuscado + "\":\n" + encontrados.trim();
    }

    private int buscarProducto(String nombre) {
        for (int i = 0; i < contador; i++) {
            if (nombres[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    private String mostrarInventario() {
        if (contador == 0) {
            return "El inventario esta vacio :(";
        }

        String lista = "=== Inventario ===\n";
        for (int i = 0; i < contador; i++) {
            lista = lista + (i + 1) + ". " + nombres[i]
                    + " - Precio: $" + precios[i]
                    + " - Existencia: " + existencias[i] + "\n";
        }
        return lista;
    }

    private String Reporte() {
        if (contador == 0) {
            return "El inventario esta vacio\nValor total: $0.0";
        }

        double valorTotal = 0.0;
        double precioMasCaro = precios[0];
        String productoMasCaro = nombres[0];

        for (int i = 0; i < contador; i++) {
            if(existencias[i]>0) {
                valorTotal = valorTotal + (precios[i] * existencias[i]);
                if (precios[i] > precioMasCaro) {
                    precioMasCaro = precios[i];
                    productoMasCaro = nombres[i];
                }
            }else{
                return "==Reporte==\nNo hay productos ";
            }
        }

        return "==Reporte==\nValor total del inventario: $" + valorTotal+"\nProducto mas caro: " + productoMasCaro + " ($" + precioMasCaro + ")";
    }

    private String menu() {
        return "==Menú==\nElige un numero para seleccionar una opcion :)\n1. Agregar producto\n2. Mostrar inventario\n3. Buscar producto\n4. Vender\n5. Reporte\n6. Salir\n(Escribe \"cancelar\" para volver al menu)";
    }

    private void limpiar() {
        nombre = "";
        precio = 0.0;
        numVenta = -1;
    }
}