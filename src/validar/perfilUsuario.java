package validar;

import java.util.Scanner;

public class perfilUsuario {
    public static void validarPerfilUsuario(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el nombre del usuario: ");
        String nombre = scanner.nextLine();

        System.out.println("Ingrese la edad del usuario: ");
        int edad = scanner.nextInt();

        System.out.println("Ingrese el saldo de la cuenta: ");
        double saldoCuenta = scanner.nextDouble();

        System.out.println("¿El usuario es premium? (true/ false) ");
        boolean premium = scanner.nextBoolean();

        //limpieza del buffer
        scanner.nextLine();
        //cerrar
        scanner.close();

        //! Logica de validacion

        boolean accesoExclusivo = (edad >= 18) && premium;
        boolean calificaPromocion = (saldoCuenta >= 1000) || (edad <=25);
        boolean perfilIncompleto = (saldoCuenta == 0) || (!nombre.equals("invitado"));
        boolean perfilActivoTotal = (!perfilIncompleto) && (accesoExclusivo || calificaPromocion);

        //!Imprimir las validaciones
        System.out.println("¿Tiene acceso exclusivo? " + accesoExclusivo);
        System.out.println("¿Califica para la promocion? " + calificaPromocion);
        System.out.println("¿Tiene el perfil incompleto? " + perfilIncompleto);
        System.out.println("¿Tiene el perfil activo? " + perfilActivoTotal);


    }
}


