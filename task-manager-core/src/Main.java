import com.matheus.taskmanager.domain.model.Task;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Task> minhaLista = new ArrayList<>(); //"Crie uma Lista que só aceita coisas do tipo Task, chamada 'minhaLista'"
        Scanner teclado = new Scanner(System.in);
        int opcao = 0;

        System.out.println("Task manager iniciado!\n");

        while (opcao !=4) {
            System.out.println("\n======MENU======");
            System.out.println("1. Adicionar Nova Tarefa");
            System.out.println("2. Listar Tarefas");
            System.out.println("3. Atualizar Status da Tarefa");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = teclado.nextInt();//Espera um número ser digitado e dar enter.

            teclado.nextLine();

            if (opcao == 1) {
                cadastrarNovaTarefa(teclado, minhaLista);
            } else if (opcao == 2) {
                System.out.println("\n --- SUAS TAREFAS --- ");

                if (minhaLista.isEmpty()) {
                    System.out.println("\n Nenhuma tarefa ainda. Que Paz!! Deseja cadastrar uma nova tarefe?");
                    System.out.println("1.Sim");
                    System.out.println("2.Não (Voltar ao menu principal!");

                    int escolha = teclado.nextInt(); //Lê a escolha do mini-menu
                    teclado.nextLine(); //Vai limpar o enter fantasma

                    if (escolha == 1) {
                        cadastrarNovaTarefa(teclado, minhaLista);
                    } else {
                        System.out.println("Tudo bem! Voltando ao menu...\n");
                    }
                } else { // O nosso "Folheador": para cada ficha dentro da minhaLista...
                    for (Task ficha : minhaLista) {
                        ficha.exibirTarefa(); // Trabalhador da classe Task que imprime os dados
                        System.out.println("-------------------------"); // Linha para separar visualmente
                    }
                }
            }
            System.out.println("Encerrando sistema... Te vejo logo!");
        }
    }
    public static void cadastrarNovaTarefa(Scanner teclado, List<Task> minhaLista) {
        System.out.print("Digite o título da tarefa: ");
        String tituloDigitado = teclado.nextLine();

        System.out.print("Digite a meta da tarefa: ");
        String metaDigitada = teclado.nextLine();

        Task novaTarefa = new Task(tituloDigitado, metaDigitada);
        minhaLista.add(novaTarefa);

        System.out.println("✅ Sensacional, você adicionou uma nova tarefa!\n");
    }
    }

