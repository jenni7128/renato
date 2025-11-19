public class Operario {
    private String nome;
    private int horastrabalhadas;
    private double salario;

    public Operario(String nome, int horastrabalhadas) {
        this.nome = nome;
        this.horastrabalhadas = horastrabalhadas;
    }

    public int calcularHoraExtra(int horastrabalhadas){
        if (horastrabalhadas <= 50) {
            return 0;
        } else {
            return horastrabalhadas - 50;
        }
    }
    public double calcularSalario(){
        if (this.calcularHoraExtra(horastrabalhadas) == 0) {
            salario = horastrabalhadas * 10;
            return salario;
        } else {
            salario = this.calcularHoraExtra(horastrabalhadas) * 20 + 500;
            return salario;
        }
    }
}
