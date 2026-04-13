import model.Desenvolvedor;
import model.Funcionario;
import model.Gerente;

public class Main {
    public static void main(String[] args) {
        Funcionario p1 = new Funcionario();
        Gerente p2 = new Gerente();
        Desenvolvedor p3 = new Desenvolvedor();
        Gerente p4 = new Gerente();
        Desenvolvedor p5 = new Desenvolvedor();

        //FUNCIONARIO
        p1.setCpf("70928965171");
        p1.setName("Pedro");
        p1.setSalarioBase(1880.00);

        //GERENTE
        p2.setCpf("000000000");
        p2.setName("Mateus");
        p2.setDepartamento("Juridico");
        p2.setSalarioBase(2000);
        p2.setBonificacaoPercentual(30);

        //DESENVOLVEDOR
        p3.setCpf("999999999");
        p3.setName("Ronaldo");
        p3.setSalarioBase(5000);
        p3.setBonusPorProjeto(1000);
        p3.setLinguaguemPrincipal("C");

        //GERENTE
        p4.setCpf("000000001");
        p4.setName("Matias");
        p4.setDepartamento("Financeiro");
        p4.setSalarioBase(2500);
        p4.setBonificacaoPercentual(10);

        //DESENVOLVEDOR
        p5.setCpf("999999998");
        p5.setName("Brenno");
        p5.setSalarioBase(1500);
        p5.setBonusPorProjeto(230);
        p5.setLinguaguemPrincipal("Python");

        p2.CalcularSalarioTotal();
        p3.CalcularSalarioTotal();
        p4.CalcularSalarioTotal();
        p5.CalcularSalarioTotal();
        p1.CalcularSalarioTotal();

        System.out.printf(p2.getName()+"\n"+p4.getName());



    }

}