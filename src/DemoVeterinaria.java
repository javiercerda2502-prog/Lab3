import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class DemoVeterinaria {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<PacienteMascota> Mascotas = new ArrayList<>();

        System.out.print("Introduce el nombre del paciente canino: ");

        String nombreMascotaC = sc.nextLine();

        System.out.print("Introduce el nombre del dueño de la mascota: ");

        String nombreDueñoC = sc.nextLine();

        PacienteMascota mascotaC = new PacienteMascota(nombreMascotaC,Especie.CANINO,9,nombreDueñoC, LocalDate.of(2026,4,15));

        Mascotas.add(mascotaC);

        System.out.println();

        System.out.print("Introduce el nombre del paciente felino: ");

        String nombreMascotaF = sc.nextLine();

        System.out.print("Introduce el nombre del dueño de la mascota: ");

        String nombreDueñoF = sc.nextLine();

        PacienteMascota mascotaF = new PacienteMascota(nombreMascotaF,Especie.FELINO,9,nombreDueñoF,LocalDate.of(2026,5,10));

        Mascotas.add(mascotaF);

        System.out.println();

        System.out.print("Introduce el nombre del paciente exotico: ");

        String nombreMascotaE = sc.nextLine();

        System.out.print("Introduce el nombre del dueño de la mascota: ");

        String nombreDueñoE = sc.nextLine();

        PacienteMascota mascotaE = new PacienteMascota(nombreMascotaE,Especie.EXOTICO,2,nombreDueñoE,LocalDate.of(2026,6,5));

        Mascotas.add(mascotaE);

        System.out.println();

        int op;

        do {

            System.out.print("Indique una opcion (1.Lista pacientes, 2.Dias para vacunar, 3.Actualizar nombre red, 4.exit): ");
            op = sc.nextInt();

            switch (op) {

                case 1: System.out.println("Lista pacientes");
                System.out.println(Mascotas);

                break;

                case 2: System.out.println("Dias para vacunar");

                    for (PacienteMascota mascota : Mascotas) {
                        System.out.println(mascota.DiasParaVacuna());
                    }

                break;

                case 3:

                    System.out.print("Actualizar nombre de la red");
                    String nuevo = sc.nextLine();
                    PacienteMascota.ActualizarNombreRed(nuevo);

                break;
            }

        }while (op != 4);

    }
}