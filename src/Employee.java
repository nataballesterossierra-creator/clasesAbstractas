public abstract class Employee  {

    public String nombre;
    private int edad;
    private int Salary;

    public Employee() {
    }

    public Employee(String nombre, int edad, int salary) {
        this.nombre = nombre;
        this.edad = edad;
        Salary = salary;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getSalary() {
        return Salary;
    }

    public void setSalary(int salary) {
        Salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", Salary=" + Salary +
                '}';
    }

    public  abstract double Salario mensual ();
    public abstract  double  displayInfo();

}
