public class Main {
public static void main(String[] args) {
java.util.Scanner sc = new java.util.Scanner(System.in);

        CuentaBancaria cuenta = new CuentaBancaria("123456", "Santiago", 50000);
        int opcion;

        do {
            System.out.println("\n--- MENU DE CUENTA BANCARIA ---");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Mostrar datos");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Monto a depositar: ");
                    double dep = sc.nextDouble();
                    cuenta.depositar(dep);
                    System.out.println("Depósito realizado.");
                    break;

                case 2:
                    System.out.print("Monto a retirar: ");
                    double ret = sc.nextDouble();
                    cuenta.retirar(ret);
                    System.out.println("Retiro procesado.");
                    break;

                case 3:
                    cuenta.mostrarDatos();
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}






