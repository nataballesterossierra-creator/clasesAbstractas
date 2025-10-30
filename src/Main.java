//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Manager M1 = new Manager("jhon",23,2500000,500000,250000);
        Manager M2 = new Manager("Sofia", 24, 2600000, 600000, 300000);

        Programmer P1 = new Programmer("",24,3000000,30,350000,500000);
        Programmer P2 = new Programmer("ADRIAN", 26, 3000000,25,300000,250000);

        System.out.println("INFORMACION DE LOS REGISTRADOS:");

        System.out.println(P1.mostrarInfo());
        System.out.println(P2.mostrarInfo());
        System.out.println(M1.mostrarInfo());
        System.out.println(M2.mostrarInfo());

        System.out.println("");
        System.out.println("SALDOS DE LAS VACACIONES:");

        System.out.println(M1.Vacaciones());
        System.out.println(P1.Vacaciones());
        System.out.println(M2.Vacaciones());
        System.out.println(P2.Vacaciones());

        System.out.println("");
        System.out.println("SALDOS DE LOS SALARIOS:");

        System.out.println(M1.calcularSalario());
        System.out.println(P1.calcularSalario());
        System.out.println(M2.calcularSalario());
        System.out.println(P2.calcularSalario());


    }
}