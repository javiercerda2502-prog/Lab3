import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PacienteMascota {

    private String nombreMascota;
    private Especie especie;
    private int pesoIdeal;
    private String nombreDueño;
    private LocalDate fechaProximaVacuna;
    private static String nombreRedVeterinaria = "VetPlus";

    public PacienteMascota(String nombreMascota, Especie especie, int  pesoIdeal, String nombreDueño, LocalDate fechaProximaVacuna) {

        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.pesoIdeal = pesoIdeal;
        this.nombreDueño = nombreDueño;
        this.fechaProximaVacuna = fechaProximaVacuna;

    }

    public String getNombreMascota() {
        return nombreMascota;
    }

    public Especie getEspecie() {
        return especie;
    }

    public int getPesoIdeal() {
        return pesoIdeal;
    }

    public long DiasParaVacuna() {

        LocalDate hoy = LocalDate.now();

        long dias = ChronoUnit.DAYS.between(hoy, fechaProximaVacuna);

        return dias;
    }

    public static void ActualizarNombreRed(String nuevoNombre) {

        nombreRedVeterinaria = nuevoNombre;

    }

    @Override
    public String toString() {
        return "Nombre Mascota = '" + nombreMascota + '\'' +
                ", Especie = " + especie +
                ", Peso Ideal = " + pesoIdeal +
                ", Nombre Dueño = '" + nombreDueño + '\'' +
                ", Fecha Proxima Vacuna = " + fechaProximaVacuna
                + '\n';
    }
}
