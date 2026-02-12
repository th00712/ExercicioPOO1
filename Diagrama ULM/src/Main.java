public class Main {
    public static void main(String[] args) {
       Estado estado1 = new Estado();
       estado1.setNome("Goias");
       estado1.setSigla("GO");

       Cidade cidade1 = new Cidade();
       cidade1.setNome("Aparecida de Goiânia");
       cidade1.setEstado(estado1);

        Endereco endereco1 = new Endereco();
        endereco1.setBairro("Cidade Vera Cruz");
        endereco1.setCep("74937520");
        endereco1.setCidade(cidade1);
        endereco1.setRua("RUA H-112 QD03");
        endereco1.setNumero("00");

        Funcionario funcionario1 = new Funcionario();
        funcionario1.setNome("Thiago Matias Rosa");
        funcionario1.setCpf("715.757.220-91");
        funcionario1.setNascimento(null);
        funcionario1.setEndereco(endereco1);

        System.out.println(funcionario1.getNome());
        System.out.println(funcionario1.getCpf());
        System.out.println(funcionario1.getNascimento());
        System.out.println(funcionario1.getEndereco());



    }


}