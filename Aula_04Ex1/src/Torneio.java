public class Torneio {
    private String nome;
    private int idade;


    Torneio (){
        nome = "Torneio de Futebol";
    }

    Torneio (String n, int i){
    nome = n;
    idade = i;
    }

    String getNome (){
        return nome;
    }

    int getIdade (){
        return idade;
    }

    void setnome (String n){
        this.nome = n;
    }

    void setIdade (int i){
        this.idade = i;
    }

    String verificarCategoria (){
        if (idade >= 5 && idade <= 7){
            return "Infantil";
        } else if (idade >= 8 && idade <= 10){
            return "Juvenil";
        } else if (idade >= 11 && idade <= 15){
            return "Adolescente";
        } else if (idade >= 16 && idade <= 30){
            return "Adulto";
        } else if (idade >= 18){
            return "Senior";
        } else {
            return "Idade inválida para participação no torneio.";
        }
    }
    void imprimirDados (){
        System.out.println("Nome do Torneio: " + nome);
        System.out.println("Idade do Participante: " + idade);
        System.out.println("Categoria: " + verificarCategoria());
    }
}