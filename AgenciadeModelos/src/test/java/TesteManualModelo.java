public class TesteManualModelo {
    public static void main(String[] args) {
        //objeto
        Modelo modelo = new Modelo(2, "Joelcio", "Masculino");
        System.out.println("teste 001: teste para verificar sala para modelo " +
                "masculino senha par " + modelo.verificarSala());


        //objeto
        Modelo modelo2 = new Modelo(2, "Marinalva", "Feminino");
        System.out.println("teste 002: teste para verificar sala para modelo " +
                "feminino senha par " + modelo2.verificarSala());

        //objeto
        Modelo modelo3 = new Modelo(1, "Astrubol", "Masculino");
        System.out.println("teste 003: teste para verificar sala para modelo " +
                "masculuno senha impar " + modelo3.verificarSala());

        //objeto
        Modelo modelo4 = new Modelo(1, "Jucelia", "Feminino");
        System.out.println("teste 004: teste para verificar sala para modelo " +
                "feminino senha impar " + modelo4.verificarSala());
    }
}
