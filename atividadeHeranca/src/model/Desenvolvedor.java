package model;

public class Desenvolvedor extends Funcionario{

    private String linguaguemPrincipal;
    private double bonusPorProjeto;

    public String getLinguaguemPrincipal() {
        return linguaguemPrincipal;
    }

    public void setLinguaguemPrincipal(String linguaguemPrincipal) {
        this.linguaguemPrincipal = linguaguemPrincipal;
    }

    public double getBonusPorProjeto() {
        return bonusPorProjeto;
    }

    public void setBonusPorProjeto(double bonusPorProjeto) {
        this.bonusPorProjeto = bonusPorProjeto;
    }

    @Override
    public void CalcularSalarioTotal(){
        System.out.println("O valor total do salário é: R$"+(getSalarioBase()+getBonusPorProjeto()));
    }
}
