package ed01;

public class Principal {
    public static void main(String[] args) {
        Listaencadeada lista = new Listaencadeada();

        lista.adicionarelemento("João");
        lista.adicionarelemento("Maria");
        lista.adicionarelemento("Pedro");
        lista.adicionarelemento("Ana");
        lista.adicionarelemento("Carlos");

        System.out.println("Lista de alunos:");
        lista.listartodos();

        lista.excluirelemento("Carlos");
        System.out.println("\nApós remover o 5º aluno:");
        lista.listartodos();

        lista.adicionarelemento("Professora Juliana");
        System.out.println("\nApós adicionar a professora:");
        lista.listartodos();

        String nome = lista.buscarelemento("Pedro"); 
        if (nome != null) {
            System.out.println("\nNome encontrado na lista!");
        } else {
            System.out.println("\nNome não encontrado na lista!");
        }
    }
}
