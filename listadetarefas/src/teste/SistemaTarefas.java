package teste;

import model.Tarefa;

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaTarefas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Tarefa> tarefas = new ArrayList<>();

        int opcao;

        do {
            System.out.println("=========GERENCIADOR DE TAREFAS=========");
            System.out.println("1 - Criar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Concluir tarefa");
            System.out.println("4 - Remover tarefa");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpa e evita erro

            switch (opcao) {

                case 1:
                    System.out.print("Título da tarefa: ");
                    String titulo = sc.nextLine();

                    System.out.print("Descrição da tarefa: ");
                    String descricao = sc.nextLine();

                    Tarefa tarefa = new Tarefa(titulo, descricao);
                    tarefas.add(tarefa);

                    System.out.println("Tarefa criada com sucesso!");
                    break;

                case 2:
                    for (Tarefa t : tarefas) {
                        t.mostrarTarefa();
                    }
                    break;

                case 3:
                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                        break;
                    }
                    for (int i = 0; i < tarefas.size(); i++) { // percorrer lista
                        System.out.print((i + 1) + " - ");
                        tarefas.get(i).mostrarTarefa();
                        // i = 0 -> primeira tarefa i = 2 segunda etc ai o i + 1 começa do 1
                    }

                    System.out.print("Qual tarefa deseja concluir? ");
                    int numero = sc.nextInt();

                    if (numero < 1 || numero > tarefas.size()) {
                        System.out.println("Digite um número válido");
                    } else {
                        Tarefa t = tarefas.get(numero - 1);
                        t.marcarConcluida();
                        System.out.println("Tarefa concluída!");
                    }

                    System.out.println("Tarefa concluída!");
                    break;

                case 4:
                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa para remover");
                    }

                    for (int i = 0; i < tarefas.size(); i++) {
                        System.out.println((i + 1) + " - ");
                        tarefas.get(i).mostrarTarefa();
                    }

                    System.out.print("Qual tarefa deseja remover? ");
                    int tarefaRemover = sc.nextInt();

                    if (tarefaRemover < 1 || tarefaRemover > tarefas.size()) {
                        System.out.println("Número inválido!");
                    } else {
                        tarefas.remove(tarefaRemover - 1);
                        System.out.println("Tarefa removida com sucesso!");
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;
            }
        } while (opcao != 0);
        sc.close();
    }
}
