
public class Programmer extends Empleado implements General {

    private int horasLaboradas;
    private int tarifaxHora;
    private int bonoExtra;

    public Programmer() {
    }

    public Programmer(String nombre, int edad, int salario, int horasLaboradas, int tarifaxHora, int bonoExtra) {
        super(nombre, edad, salario);
        this.horasLaboradas = horasLaboradas;
        this.tarifaxHora = tarifaxHora;
        this.bonoExtra = bonoExtra;
    }

    public int getHorasLaboradas() {
        return horasLaboradas;
    }

    public void setHorasLaboradas(int horasLaboradas) {
        this.horasLaboradas = horasLaboradas;
    }

    public int getTarifaxHora() {
        return tarifaxHora;
    }

    public void setTarifaxHora(int tarifaxHora) {
        this.tarifaxHora = tarifaxHora;
    }

    public int getBonoExtra() {
        return bonoExtra;
    }

    public void setBonoExtra(int bonoExtra) {
        this.bonoExtra = bonoExtra;
    }


    @Override
    public String toString() {
        return super.toString()+ "Programmer{" +
                "horasLaboradas=" + horasLaboradas +
                ", tarifaxHora=" + tarifaxHora +
                ", bonoExtra=" + bonoExtra +
                ", nombre='" + nombre + '\'' +
                '}';
    }

    @Override
    public int calcularSalario() {
        return  salario+ (horasLaboradas*tarifaxHora) + bonoExtra;
    }

    @Override
    public int Vacaciones() {
        return (int)  (salario*0.3);
    }

    @Override
    public String mostrarInfo() {
        return "Programmer:"+ "Nombre:" + nombre + '\'' + ", Edad:" + getEdad() + '\''+ "Pago Vacaciones:"+ Vacaciones()+'\''+  "Salario de este mes: "+calcularSalario() ;
    }
}
