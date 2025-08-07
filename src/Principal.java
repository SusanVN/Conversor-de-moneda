import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura= new Scanner(System.in);

        ConsultarMonedas consulta=new ConsultarMonedas();


        int opcion=0;
        while (opcion!=8){
            System.out.println("*****************\n"+
                    "Bienvenidos al Conversor De Monedas\n"+
                    "Ingresa la conversión que deseas realizar\n"+
                    "1. Dollar a Peso Argentino\n"+
                    "2. Peso Argentino a Dollar\n"+
                    "3. Dolar a Real Brasileño\n"+
                    "4. Real Brasilero a Dollar\n"+
                    "5. Dollar a Peso Colombiano\n"+
                    "6. Peso Colombiano a Dollar\n"+
                    "7. Convertir a otra moneda\n"+
                    "8. Salir");
            opcion=lectura.nextInt();
            lectura.nextLine();

            switch (opcion){
                case 1:
                    ConvertirMonedas.convertir("USD","ARS", consulta,lectura);
                    break;

                case 2:
                    ConvertirMonedas.convertir("ARS","USD", consulta,lectura);
                    break;

                case 3:
                    ConvertirMonedas.convertir("USD","BRL", consulta,lectura);
                    break;

                case 4:
                    ConvertirMonedas.convertir("BRL","USD", consulta,lectura);
                    break;

                case 5:
                    ConvertirMonedas.convertir("USD","COP", consulta,lectura);
                    break;

                case 6:
                    ConvertirMonedas.convertir("COP","USD", consulta,lectura);
                    break;

                case 7:
                    ConvertirMonedas.convertirOtraMoneda(consulta,lectura);
                    break;

                case 8:
                    System.out.println("Saliendo");
                    break;
            }

        }
    }
}

