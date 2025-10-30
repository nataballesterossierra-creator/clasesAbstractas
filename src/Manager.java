public class Manager extends Empleado implements General {


    private int bonoGestion;
    private int bonosExtras;

    public Manager() {
    }

    public Manager(String nombre, int edad, int salario, int bonoGestion, int bonosExtras) {
        super(nombre, edad, salario);
        this.bonoGestion = bonoGestion;
        this.bonosExtras = bonosExtras;
    }

    public int getBonoGestion() {
        return bonoGestion;
    }

    public void setBonoGestion(int bonoGestion) {
        this.bonoGestion = bonoGestion;
    }

    public int getBonosExtras() {
        return bonosExtras;
    }

    public void setBonosExtras(int bonosExtras) {
        this.bonosExtras = bonosExtras;
    }

    @Override
    public String toString() {
        return super.toString()+ "Manager{" +
                "bonoGestion=" + bonoGestion +
                ", bonosExtras=" + bonosExtras +
                ", nombre='" + nombre + '\'' +
                '}';
    }

    @Override
    public int calcularSalario() {
        return salario+bonoGestion+bonosExtras;
    }

    @Override
    public int Vacaciones() {
        return (int) (salario*0.3);
    }

    @Override
    public String mostrarInfo() {
        return "Manger:"+ "Nombre:" + nombre + '\'' + ", Edad:" + getEdad() + '\''+ "Pago Vacaciones:"+ Vacaciones()+'\''+  "Salario de este mes: "+calcularSalario() ;
    }
}
