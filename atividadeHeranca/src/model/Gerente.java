package model;

public class Gerente extends Funcionario {
    private String departamento;
    private double bonificacaoPercentual;

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getBonificacaoPercentual() {
        return bonificacaoPercentual;
    }

    public void setBonificacaoPercentual(double bonificacaoPercentual) {
        this.bonificacaoPercentual = bonificacaoPercentual;
    }

    @Override
    public void CalcularSalarioTotal(){

        double percent = getBonificacaoPercentual()/100;
        double totalPercent = getSalarioBase()*percent;
        System.out.println("O salário base com o percentual é: R$"+ (getSalarioBase()+totalPercent));
    }

}
