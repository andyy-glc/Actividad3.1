package clinica;

public class Receta {

    private String medicamentos[];
    private String recomendaciones[];

    public Receta(String medicamentos[], String recomendaciones[]) {
        this.medicamentos = medicamentos;
        this.recomendaciones = recomendaciones;
    }

    public String[] getMedicamentos(){
        return this.medicamentos;
    }

    public String[] getRecomendaciones(){
        return this.recomendaciones;
    }

    @Override
    public String toString() {
        return "Receta{" +
                "medicamentos=" + medicamentos.length +
                ", recomendaciones=" + recomendaciones.length +
                '}';
    }
}