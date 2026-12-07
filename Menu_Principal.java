import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu_Principal{
    static Scanner sc = new Scanner(System.in);

    static final double PRECIO_BASICO = 20.0; //Precio del servicio basico
    static final double PRECIO_PESADO = 35.0; //Precio del servicio pesado
    static final double PORCENTAJE_DESCUENTO = 0.20; // 20% de descuento
    static final double IVA_PORCENTAJE = 0.16; //IVA
    static final double PESO_MINIMO = 5.0; //Peso minimo para aplicar descuento
    static final int MAX_REGISTROS = 10; //Limite de registros

    static String[] nombres = new String[MAX_REGISTROS];
    static String[] telefonos = new String[MAX_REGISTROS];
    static double[] pesos = new double[MAX_REGISTROS];
    static String[] servicios = new String[MAX_REGISTROS];
    static String[] pagosMetodo = new String[MAX_REGISTROS];
    static double[] totales = new double[MAX_REGISTROS];

    static String nombreBuscado = "";
    
    static String nombre = "";
    static String numcel = "";
    static double peso = 0;
    static int opServicio = 0;
    static String tipoServicio = "";
    static int opMetodoPago = 0;
    static String metodoPago = "";

    static double precioPorKg = 0;
    static double subtotal = 0;
    static double descuento = 0;
    static double iva = 0;
    static double total = 0;

    static boolean registrado = false;
    static boolean servicioActivo = false;

    static int contadorServicios = 0;



    //---------------------------------------------------------
    //                   Funciones del menú
    //---------------------------------------------------------



    public static void menuPrincipal(){
        System.out.println("================================");
        System.out.println("LAVANDERIA LAVAQUITA");
        System.out.println("================================");
        System.out.println("Seleccione una opcion: ");
        System.out.println("1• Registro cliente");
        System.out.println("2• Servicios");
        System.out.println("3• Ticket");
        System.out.println("4• Registros");
        System.out.println("5• Salir");
    }



    public static void menuRegistro(){
        System.out.println("================================");
        System.out.println("REGISTRO");
        System.out.println("================================");
        
        do{
            System.out.println(" Nombre del cliente: ");
                nombre = sc.nextLine().trim();
                if(nombre.length() < 3){
                    System.out.println("El nombre debe tener al menos 3 caracteres, vuelve a intentarlo.");
                }else if(!nombre.matches("[\\p{L} ]+")){
                    System.out.println("El nombre solo puede tener letras y espacios, vuelve a intentarlo.");
                }
        } while (nombre.length() < 3 || !nombre.matches("[\\p{L} ]+"));

        do{
            System.out.println(" Numero de telefono: ");
            numcel = sc.nextLine();
                if(numcel.length() < 10){
                System.out.println("El número telefonico debe incluir solo 10 numeros y no letras, vuelve a intentarlo.");
                }else if(!numcel.matches("\\d{10}")){
                    System.out.println("El número telefonico debe incluir solo 10 numeros y no letras, vuelve a intentarlo.");
                }
        }while (numcel.length() < 10 || !numcel.matches("\\d{10}"));     
    }


    public static void menuServicios(){
        System.out.println("================================");
        System.out.println("SERVICIOS");
        System.out.println("================================");    
        while(opServicio != 1 && opServicio != 2){
            System.out.println(" Tipo de servicio: ");
            System.out.println(" 1• Básico ----- $20 por kg ");
            System.out.println(" 2• Pesado ----- $35 por kg ");
            if (sc.hasNextInt()) {
                opServicio = sc.nextInt();
                sc.nextLine();
                if(opServicio != 1 && opServicio != 2){
                    System.out.println("opcion invalida, vuelve a intentarlo.");
                }
            }else{
                System.out.println("No puedes ingresar letras, vuelve a intentarlo usando números.");
                sc.nextLine(); 
            }
        }                                      
        do{ 
            System.out.println(" Peso de la ropa (Kg): ");
            if (sc.hasNextDouble()) {
                peso = sc.nextDouble();   
                if (peso <= 0 || peso >= 50) {
                    System.out.println("El peso debe ser mayor a 0 y maximo 50 kg.");
                }
            } else {
                System.out.println("No puedes ingresar letras, vuelve a intentarlo usando números.");
                sc.nextLine(); 
                peso = 0;
            }
        } while (peso <= 0 || peso >= 50);
    
        sc.nextLine();

        while(opMetodoPago != 1 && opMetodoPago != 2){
            System.out.println(" Método de pago: ");
            System.out.println(" 1• Efectivo ");
            System.out.println(" 2• Tarjeta ");
            if (sc.hasNextInt()) {
                opMetodoPago = sc.nextInt();
                sc.nextLine();
                if(opMetodoPago != 1 && opMetodoPago != 2){
                    System.out.println("opcion invalida, vuelve a intentarlo.");
                } 
            }else{
                System.out.println("No puedes ingresar letras, vuelve a intentarlo usando números.");
                sc.nextLine();     
            }    
        }
        if(opMetodoPago == 1){
            metodoPago = "Efectivo";
        }else{
            metodoPago = "Tarjeta";
        } 

        //Funsion para calculos:
        calcularTotal(peso, opServicio);
    }



    public static void menuTiket(){
        System.out.println("================================");
        System.out.println("TICKET");
        System.out.println("================================");
        System.out.println("Nombre: " + nombre);
        System.out.println("Num. celular: " + numcel);
        System.out.println("Peso de ropa: " + peso + "kg");
        System.out.println("Tipo de servicio: " + tipoServicio);
        System.out.println("Precio por kg: $" + precioPorKg);
        System.out.println("Método de pago: " + metodoPago);                 
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento: -$" + descuento);
        System.out.println("IVA: +$" + iva);
        System.out.println("Total: $" + total);        
    }



    public static void menuRegistros(){
        if(contadorServicios == 0){
            System.out.println("No hay registros guardados");
        }else{
            int opRegistros = 0;            
            System.out.println("================================");
            System.out.println("REGISTROS");
            System.out.println("================================");
            while(opRegistros != 1 && opRegistros != 2){
                System.out.println(" Seleccione una opcion: ");
                System.out.println(" 1• Ver todos los registros");
                System.out.println(" 2• Buscar por nombre");                         
                if(sc.hasNextInt()){
                    opRegistros = sc.nextInt();
                    sc.nextLine();
                    if(opRegistros != 1 && opRegistros != 2){
                        System.out.println("Opcion invalida, vuelve a intentarlo.");
                    }
                }else{
                    System.out.println("No puedes ingresar letras, vuelve a intentarlo usando números.");
                    sc.nextLine();
                }
            }
            if(opRegistros == 1){   
            System.out.println("================================");
            System.out.println("TODOS LOS REGISTROS");
            System.out.println("================================");
            mostrarRegistros();         
            }else if(opRegistros == 2){
                System.out.println("================================");
                System.out.println("BUSCAR REGISTRO ");
                System.out.println("================================");
                buscarNombre(nombreBuscado);
            }
        }
    }



    public static void menuSalir(){
        System.out.println("--------------------------------");
        System.out.println("Servicios realizados: " + contadorServicios);
        System.out.println("¡Vuelva pronto!");
    }



    //---------------------------------------------------------
    //                Funciones de registros
    //---------------------------------------------------------



    public static void ordenarPorNombre(){
        String auxTexto;
        double auxNumero;
        for(int i = 0; i < contadorServicios - 1; i++){
            for(int j = 0; j < contadorServicios - 1 - i; j++){
                if(nombres[j].compareToIgnoreCase(nombres[j + 1]) > 0){
                    auxTexto = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = auxTexto;

                    auxTexto = telefonos[j];
                    telefonos[j] = telefonos[j + 1];
                    telefonos[j + 1] = auxTexto;

                    auxNumero = pesos[j];
                    pesos[j] = pesos[j + 1];
                    pesos[j + 1] = auxNumero;

                    auxTexto = servicios[j];
                    servicios[j] = servicios[j + 1];
                    servicios[j + 1] = auxTexto;

                    auxTexto = pagosMetodo[j];
                    pagosMetodo[j] = pagosMetodo[j + 1];
                    pagosMetodo[j + 1] = auxTexto;

                    auxNumero = totales[j];
                    totales[j] = totales[j + 1];
                    totales[j + 1] = auxNumero;
                }
            }
        }
    }



    public static void mostrarRegistros(){  
        for(int i = 0; i < contadorServicios; i++){
            System.out.println("Registro #" + (i + 1));
            System.out.println("Nombre: " + nombres[i]);
            System.out.println("Num. celular: " + telefonos[i]);
            System.out.println("Peso de ropa: " + pesos[i] + "kg");
            System.out.println("Tipo de servicio: " + servicios[i]);
            System.out.println("Método de pago: " + pagosMetodo[i]);
            System.out.println("Total: $" + totales[i]);
            System.out.println("--------------------------------");
        }
    }



    static void buscarNombre(String nombreBuscado) {
        boolean encontrado = false;
        do{
            System.out.println(" Nombre que desea buscar: ");
            nombreBuscado = sc.nextLine().trim();
            if(nombreBuscado.length() < 3){
                System.out.println("El nombre debe tener al menos 3 caracteres, vuelve a intentarlo.");
            }else if(!nombreBuscado.matches("[\\p{L} ]+")){
                System.out.println("El nombre solo puede tener letras y espacios, vuelve a intetarlo.");
            }
        } while (nombreBuscado.length() < 3 || !nombreBuscado.matches("[\\p{L} ]+"));
        for (int i = 0; i < contadorServicios; i++) {
            if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
                encontrado = true;
                System.out.println("Registro #" + (i + 1));
                System.out.println("Nombre: " + nombres[i]);
                System.out.println("Num. celular: " + telefonos[i]);
                System.out.println("Peso de ropa: " + pesos[i] + "kg");
                System.out.println("Tipo de servicio: " + servicios[i]);
                System.out.println("Método de pago: " + pagosMetodo[i]);
                System.out.println("Total: $" + totales[i]);
                System.out.println("--------------------------------");
            }
        }
        if(!encontrado){
            System.out.println(nombreBuscado + " no está registrado.");
        }
        
    }



    public static void guardarRegistro(){
        nombres[contadorServicios] = nombre;
        telefonos[contadorServicios] = numcel;
        pesos[contadorServicios] = peso;
        servicios[contadorServicios] = tipoServicio;
        pagosMetodo[contadorServicios] = metodoPago;
        totales[contadorServicios] = total;
        contadorServicios++;

        // Guarda el registro en reportes.txt separado por punto y coma
     try {
            FileWriter fw = new FileWriter("reportes.txt", true);
            PrintWriter pw = new PrintWriter(fw);
            pw.println(nombre + ";" + numcel + ";" + peso + ";" + tipoServicio + ";" + metodoPago + ";" + total);
            pw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar el registro.");
        }
    }
    


    public static void cargarRegistros(){
    String linea;
    try {                                                     //try
        FileReader fr = new FileReader("reportes.txt");
        BufferedReader br = new BufferedReader(fr);
        

        while((linea = br.readLine()) != null && contadorServicios < MAX_REGISTROS){
            if(!linea.trim().isEmpty()){
                String[] datos = linea.split(";");
                nombres[contadorServicios] = datos[0];
                telefonos[contadorServicios] = datos[1];
                pesos[contadorServicios] = Double.parseDouble(datos[2]);
                servicios[contadorServicios] = datos[3];
                pagosMetodo[contadorServicios] = datos[4];
                totales[contadorServicios] = Double.parseDouble(datos[5]);
                contadorServicios++;
            }
        }

        br.close();
    } catch (IOException e) {                                          //catch
        System.out.println("Error al cargar los registros.");
    }
    }



    //---------------------------------------------------------
    //                   Funciones de cálculos
    //---------------------------------------------------------


    
    public static double obtenerPrecioPorKg(int opServicio){
        double precio = 0;
        if(opServicio == 1){
            precio = PRECIO_BASICO;
            tipoServicio = "Básico";
        } else if(opServicio == 2){
            precio = PRECIO_PESADO;
            tipoServicio = "Pesado";
        }
        return precio;
    }



    public static double calcularTotal(double peso, int tiposervicio){
        precioPorKg = obtenerPrecioPorKg(tiposervicio);
        subtotal = peso * precioPorKg;
        descuento = 0;
        if(peso >= PESO_MINIMO){
            descuento = subtotal * PORCENTAJE_DESCUENTO;
        }
        iva = (subtotal - descuento) * IVA_PORCENTAJE;
        total = subtotal - descuento + iva;
        return total;
    }


    
    public static void reiniciarDatos(){
        nombre = "";
        numcel = "";
        peso = 0;
        opServicio = 0;
        tipoServicio = "";
        opMetodoPago = 0;
        metodoPago = "";

        registrado = false;
        servicioActivo = false;
    }



    //---------------------------------------------------------
    //                 Funciones de botones
    //---------------------------------------------------------



    public static boolean deseaContinuar(){
        int opcion = 0;
        do{
            System.out.print("1• Continuar     ");
            System.out.println("2• Cancelar");
        try {
            opcion = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("No puedes ingresar letras, selecciona una opcion valida (1 o 2).");
            sc.nextLine(); // Limpiar el buffer de entrada
        }
            if(opcion > 2 || opcion <= 0){
                System.out.println("Opcion erronea");
            }
        }while(opcion > 2 || opcion <= 0);
        
        return opcion == 1;
    }



    public static void volver(){
        int opcion = 0;
        do{     
            System.out.println("1• Volver");
            try {
                opcion = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("No puedes ingresar letras, selecciona \"1\" para volver.");
                sc.nextLine(); // Limpiar el buffer de entrada
            }
                if(opcion != 1){
                    System.out.println("Opcion erronea");
                }
        }while(opcion != 1);
    }



    //---------------------------------------------------------
    //                    Codico del main
    //---------------------------------------------------------



    public static void main(String args[]){
        cargarRegistros();
        int opMainMenu = 0;       
        do{
            menuPrincipal();
            if(sc.hasNextInt()){
                opMainMenu = sc.nextInt();
                sc.nextLine(); 
                switch(opMainMenu){
                    case 1: 
                            if(contadorServicios == MAX_REGISTROS){
                                System.out.println("Ya no hay espacio para más registros");
                                volver();
                                break;
                            }
                            menuRegistro(); 
                            registrado = true;
                            if(!deseaContinuar()){
                                reiniciarDatos();
                                break;
                            }                                   
                    case 2:
                            if(registrado){
                                menuServicios();
                                servicioActivo = true;
                                if(!deseaContinuar()){
                                    reiniciarDatos();
                                    break;
                                }
                            }else{
                                System.out.println("No estas registrado");
                                volver();
                                break;                   
                            }                       
                    case 3:
                            if(servicioActivo){
                                menuTiket();  
                                guardarRegistro();
                                reiniciarDatos();                          
                                volver();
                                break;           
                            }else{
                                System.out.println("No tienes un servicio activo");
                                volver();
                                break;                  
                            }
                    case 4:
                            ordenarPorNombre();
                            menuRegistros();
                            volver();
                            break; 
                    case 5: 
                            menuSalir();
                            break;
                    default: System.out.println("Opcion erronea");
                }
            }else{
                System.out.println("No puedes ingresar letras, vuelve a intentarlo usando números.");
                sc.nextLine();
            }
        }while(opMainMenu != 5);
            sc.close();
    }
}
