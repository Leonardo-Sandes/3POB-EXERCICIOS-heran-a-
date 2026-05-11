public class Main {
    public static void main(String[] args) {
        
        Funcionario funcionario = new Funcionario("111.222.333-44", 2500.00);
        System.out.println("=== Dados do Funcionário ===");
        System.out.println("CPF: " + funcionario.getCpf());
        System.out.println("Salário: R$ " + funcionario.getSalario());

        Vendedor vendedor = new Vendedor("555.666.777-88", 3000.00, 500.00);
        System.out.println("\n=== Dados do Vendedor ===");
        System.out.println("CPF: " + vendedor.getCpf());
        System.out.println("Salário Fixo: R$ " + vendedor.getSalario());
        System.out.println("Comissão: R$ " + vendedor.getComissao());
        System.out.println("Remuneração Total: R$ " + (vendedor.getSalario() + vendedor.getComissao()));

        Diretor diretor = new Diretor("999.888.777-66", 12000.00, 3500.00);
        System.out.println("\n=== Dados do Diretor ===");
        System.out.println("CPF: " + diretor.getCpf());
        System.out.println("Salário Fixo: R$ " + diretor.getSalario());
        System.out.println("Bonificação: R$ " + diretor.getBonificacao());
        System.out.println("Remuneração Total: R$ " + (diretor.getSalario() + diretor.getBonificacao()));
        
    }
}