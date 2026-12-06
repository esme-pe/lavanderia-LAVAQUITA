import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Menu_Principal{
    static Scanner sc = new Scanner(System.in);

    static final double PRECIO_BASICO = 20.0;
    static final double PRECIO_PESADO = 35.0;
    static final double PORCENTAJE_DESCUENTO = 0.20; // 20% de descuento
    static final double IVA_PORCENTAJE = 0.16; //IVA
    static final double PESO_MINIMO = 5.0; //Peso minimo para aplicar descuento
    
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



    public static void menuPrincipal(){
        System.out.println("================================");
        System.out.println("LAVANDERIA LAVAQUITA");
        System.out.println("================================");
        System.out.println("Seleccione una opcion: ");
        System.out.println("1• Registrarse");
        System.out.println("2• Servicios");
        System.out.println("3• Reportes");
        System.out.println("4• Salir");
    }



    public static void menuRegistro(){
        System.out.println("================================");
        System.out.println("REGISTRO");
        System.out.println("================================");
        
        do{
            System.out.println(" Nombre del cliente ");
                nombre = sc.nextLine().trim();
                if(nombre.length() < 3){
                    System.out.println("El nombre debe tener al menos 3 caracteres, vuelve a intentarlo.");
                }else if(!nombre.matches("[\\p{L} ]+")){
                    System.out.println("El nombre solo puede tener letras y espacios, vuelve a intetarlo.");
                }
        } while (nombre.length() < 3 || !nombre.matches("[\\p{L} ]+"));

        do{
            System.out.println(" Numero de telefono ");
            numcel = sc.nextLine();
                if(numcel.length() < 10){
                System.out.println("El número telefonico debe incluir solo 10 numeros y no letras, vuelve a intentarlo.");
                }else if(!numcel.matches("\\d{10}")){
                    System.out.println("El número telefonico debe incluir solo 10 numeros y no letras, vuelve a intentarlo.");
                }
        }while (numcel.length() < 10 || !numcel.matches("\\d{10}"));

        while(opMetodoPago != 1 && opMetodoPago != 2){
            System.out.println(" Tipo de servicio: ");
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
                opMetodoPago = 0;
            }    
        }
        if(opMetodoPago == 1){
            metodoPago = "Efectivo";
        }else{
            metodoPago = "Tarjeta";
        }      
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
                opServicio = 0;
            }
        }                                      
        do{ 
            System.out.println(" Peso de la ropa (Kg) ");
            if (sc.hasNextDouble()) {
                peso = sc.nextDouble();   
                if (peso <= 0) {
                    System.out.println("El peso no puede ser cero o negativo, vuelve a intentarlo.");
                }
            } else {
                System.out.println("No puedes ingresar letras, vuelve a intentarlo usando números.");
                sc.nextLine(); 
                peso = 0;
            }
        } while (peso <= 0);
    
        sc.nextLine();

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



    public static void guardarTicket(){
        FileWriter fw = new FileWriter("reportes.txt", true);
        PrintWriter pw = new PrintWriter(fw);

        pw.println("================================");
        pw.println("TICKET");
        pw.println("================================");
        pw.println("Nombre: " + nombre);
        pw.println("Num. celular: " + numcel);
        pw.println("Peso de ropa: " + peso + "kg");
        pw.println("Tipo de servicio: " + tipoServicio);
        pw.println("Precio por kg: $" + precioPorKg);
        pw.println("Método de pago: " + metodoPago);
        pw.println("Subtotal: $" + subtotal);
        pw.println("Descuento: -$" + descuento);
        pw.println("IVA: +$" + iva);
        pw.println("Total: $" + total);
        pw.println();

        pw.close();
    }



    public static void leerReportes(){
        FileReader fr = new FileReader("reportes.txt");
        BufferedReader br = new BufferedReader(fr);
        String linea;

        while ((linea = br.readLine()) != null) {
            System.out.println(linea);
        }

        br.close();
    }



    public static void menuSalir(){
        System.out.println("--------------------------------");
        System.out.println("Servicios realizados: " + contadorServicios);
        System.out.println("¡Vuelva pronto!");
    }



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



    public static boolean deseaContinuar(){
        int opcion = 0;
        do{
            System.out.print("1• Continuar     ");
            System.out.println("2• Cancelar");
            opcion = sc.nextInt();
            sc.nextLine();
            if(opcion > 2 || opcion <= 0){
                System.out.println("Opcion erronea");
            }
        }while(opcion > 2 || opcion <= 0);
        
        return opcion == 1;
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



    public static void volver(){
        int opcion;
        do{     
            System.out.println("1• Volver");
            opcion = sc.nextInt();
            sc.nextLine();
            if(opcion != 1){
                System.out.println("Opcion erronea");
            }
        }while(opcion != 1);
    }



    public static void main(String args[]){
        int opMainMenu;       
        do{
            menuPrincipal();
            opMainMenu = sc.nextInt();
            sc.nextLine(); 
            switch (opMainMenu){
                case 1: 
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
                            guardarTicket();
                            reiniciarDatos();
                            contadorServicios ++;                          
                            volver();
                            break;           
                        }else{
                            leerReportes();
                            volver();
                            break;                  
                        }
                case 4: 
                        menuSalir();
                        break;
                default: System.out.println("Opcion erronea");
            }
        }while(opMainMenu != 4);
        sc.close();
    }
}
