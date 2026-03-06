
package clinica;

        import java.time.LocalDate;
        import java.time.Period;

public class Paciente {

    private String nombre;
    private String rfc;
    private LocalDate fechaNacimiento;

    private Consulta consultas[];
    private int indiceConsultas;
    private int limiteConsultas;

    public Paciente(String nombre, String rfc, LocalDate fechaNacimiento, int limiteConsultas) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.fechaNacimiento = fechaNacimiento;

        this.limiteConsultas = limiteConsultas;
        this.consultas = new Consulta[limiteConsultas];
        this.indiceConsultas = 0;
    }

    public void agregarConsulta(Consulta consulta){
        if(this.indiceConsultas < this.limiteConsultas){
            this.consultas[this.indiceConsultas] = consulta;
            this.indiceConsultas++;
        }
    }

    public int calcularEdad(){
        return Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
    }

    public String getNombre(){
        return this.nombre;
    }

    public String getRFC(){
        return this.rfc;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nombre='" + nombre + '\'' +
                ", rfc='" + rfc + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", consultas=" + indiceConsultas +
                '}';
    }
}