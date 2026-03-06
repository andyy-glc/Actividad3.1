package clinica;

import java.time.LocalDate;

public class Consulta {

    private LocalDate fecha;
    private String sintomas[];
    private int indiceSintomas;
    private int limiteSintomas;

    private double temperatura;
    private double peso;
    private double estatura;

    private String diagnostico[];
    private int indiceDiagnostico;
    private int limiteDiagnostico;

    private Receta receta;

    public Consulta(LocalDate fecha, double temperatura,
                    double peso, double estatura, int limiteSintomas, int limiteDiagnostico) {

        this.fecha = fecha;
        this.temperatura = temperatura;
        this.peso = peso;
        this.estatura = estatura;

        this.limiteSintomas = limiteSintomas;
        this.sintomas = new String[limiteSintomas];
        this.indiceSintomas = 0;

        this.limiteDiagnostico = limiteDiagnostico;
        this.diagnostico = new String[limiteDiagnostico];
        this.indiceDiagnostico = 0;
    }

    public void agregarSintoma(String sintoma){
        if(this.indiceSintomas < this.limiteSintomas){
            this.sintomas[this.indiceSintomas] = sintoma;
            this.indiceSintomas++;
        }
    }

    public void agregarDiagnostico(String diag){
        if(this.indiceDiagnostico < this.limiteDiagnostico){
            this.diagnostico[this.indiceDiagnostico] = diag;
            this.indiceDiagnostico++;
        }
    }

    public void setReceta(Receta receta){
        this.receta = receta;
    }

    public LocalDate getFecha(){
        return this.fecha;
    }

    public double getTemperatura(){
        return this.temperatura;
    }

    public double getPeso(){
        return this.peso;
    }

    public double getEstatura(){
        return this.estatura;
    }

    @Override
    public String toString() {
        return "Consulta{" +
                "fecha=" + fecha +
                ", temperatura=" + temperatura +
                ", peso=" + peso +
                ", estatura=" + estatura +
                '}';
    }
}