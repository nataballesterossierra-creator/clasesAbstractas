import java.util.Scanner;

public class Programmer extends Employee implements Calcular{


    private int salarioQuincenal=2500000;
    private int horasextra=500000;
    private int salarioTotal=0;

    Scanner teclado = new Scanner(System.in);

    public Programmer() {
    }

    public Programmer(String nombre, int edad, int salary, int salarioQuincenal, int horasextra, int salarioTotal, Scanner teclado) {
        super(nombre, edad, salary);
        this.salarioQuincenal = salarioQuincenal;
        this.horasextra = horasextra;
        this.salarioTotal = salarioTotal;
        this.teclado = teclado;
    }

    public int getSalarioQuincenal() {
        return salarioQuincenal;
    }

    public void setSalarioQuincenal(int salarioQuincenal) {
        this.salarioQuincenal = salarioQuincenal;
    }

    public int getHorasextra() {
        return horasextra;
    }

    public void setHorasextra(int horasextra) {
        this.horasextra = horasextra;
    }

    public int getSalarioTotal() {
        return salarioTotal;
    }

    public void setSalarioTotal(int salarioTotal) {
        this.salarioTotal = salarioTotal;
    }

    @Override
    public String toString() {
        return "Programmer{" +
                "salarioQuincenal=" + salarioQuincenal +
                ", horasextra=" + horasextra +
                ", salarioTotal=" + salarioTotal +
                ", teclado=" + teclado +
                '}';
    }

    @Override
    public double calculateSalary() {
        int extras= teclado.nextInt();
        double salary = (salarioQuincenal+ (horasextra*extras));
    }

    @Override
    public String displayInfo() {
        return super. toString()+"Programmer: nombre='\" + nombre + '\\'' +\n" + "                \", edad=\" + edad +\n" + "                \", Salary=\" + Salary +;

    }

    @Override
    public double calcularSalario() {
        return 0;
    }

    @Override
    public String mostrarInfo() {
        return "";
    }
}
