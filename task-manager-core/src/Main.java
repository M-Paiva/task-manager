import com.matheus.taskmanager.domain.enums.TaskStatus;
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

        while (opcao !=6) {
            System.out.println("\n======MENU======");
            System.out.println("1. Adicionar Nova Tarefa");
            System.out.println("2. Listar Tarefas");
            System.out.println("3. Atualizar Status da Tarefa");
            System.out.println("4. Excluir tarefa");
            System.out.println("5. Exibir tarefas concluidas");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = teclado.nextInt();//Espera um número ser digitado e dar enter.

            teclado.nextLine();

            if (opcao == 1) {
                cadastrarNovaTarefa(teclado, minhaLista);
            } else if (opcao == 2) {
                System.out.println("\n --- SUAS TAREFAS --- ");

                if (minhaLista.isEmpty()) {
                    System.out.println("\n Nenhuma tarefa cadastrada ainda. Que Paz!! Deseja cadastrar uma nova tarefa?");
                    System.out.println("1.Sim");
                    System.out.println("2.Não (Voltar ao menu principal!)");

                    int escolha = teclado.nextInt(); //Lê a escolha do mini-menu
                    teclado.nextLine(); //Vai limpar o enter fantasma

                    if (escolha == 1) {
                        cadastrarNovaTarefa(teclado, minhaLista);
                    } else {
                        System.out.println("Tudo bem! Voltando ao menu...\n");
                    }
                } else { // O nosso "Folheador": para cada ficha dentro da minhaLista...
                        for (Task ficha : minhaLista) {
                            if (ficha.getStatus() != TaskStatus.CONCLUIDA){
                                ficha.exibirTarefa(); // Trabalhador da classe Task que imprime os dados
                                System.out.println("-------------------------"); // Linha para separar visualmente
                            }
                        }
                }
            }else if (opcao == 3) {
                System.out.println("\n--- ATUALIZAR STATUS DE TAREFA ---");

                if (minhaLista.isEmpty()) {
                    System.out.println("❌ Sua lista está vazia! Não há tarefas para atualizar.");
                } else {
                    System.out.print("Digite o título da tarefa que você quer buscar: ");
                    String tituloBusca = teclado.nextLine();

                    boolean achou = false;

                    for (Task ficha : minhaLista) {

                        if (ficha.getTitulo().equalsIgnoreCase(tituloBusca)) {
                            achou = true;
                            System.out.println("✅ Tarefa encontrada: " + ficha.getTitulo());
                            System.out.println("\nQual será o novo status?");
                            System.out.println("1. Incompleta");
                            System.out.println("2. Em Andamento");
                            System.out.println("3. Concluída");
                            System.out.print("Escolha uma opção: ");

                            int escolhaStatus = teclado.nextInt();
                            teclado.nextLine(); // Varrendo o "enter" fantasma

                            if (escolhaStatus == 1) {
                                // Entregando a credencial oficial do Enum
                                ficha.setStatus(TaskStatus.INCOMPLETA);
                                System.out.println("✅ Status atualizado para 'INCOMPLETA'!");
                            } else if (escolhaStatus == 2) {
                                ficha.setStatus(TaskStatus.EM_ANDAMENTO);
                                System.out.println("✅ Status atualizado para 'EM ANDAMENTO'!");
                            } else if (escolhaStatus == 3) {
                                ficha.setStatus(TaskStatus.CONCLUIDA);
                                System.out.println("✅ Status atualizado para 'CONCLUÍDA'!");
                            } else {
                                System.out.println("❌ Opção inválida. O status não foi alterado.");
                            }
                            break;
                        }
                    }
                    if (!achou) {
                        System.out.println("❌ Tarefa não encontrada! Verifique o título digitado.");
                    }
                }
            } else if (opcao == 4) {
                    System.out.println("\n--- EXCLUIR TAREFA ---");

                    if (minhaLista.isEmpty()) {
                    System.out.println("❌ Não há nenhuma tarefa para excluir!");
                    } else {
                        System.out.println("Digite o titulo da tarefa que deseja excluir: ");
                        String tituloExcluir = teclado.nextLine();
                        boolean achou = false;

                        // Usamos um for com índice (i) para agregar um numero temporario a cada task
                        for (int i = 0; i < minhaLista.size(); i++){
                            Task t = minhaLista.get(i); //Aqui é como se pegasse a task ja numerada na mão

                        //Se a task contiver o titulo que foi buscado ele completará o comando
                            if (t.getTitulo().equalsIgnoreCase(tituloExcluir)) {
                                minhaLista.remove(i); //Aqui é feita a exclusão
                                achou = true;
                                System.out.println("🗑️ A tarefa " + tituloExcluir + " foi Excluída com sucesso!");
                                break; // Para a busca assim que encontrar
                            }
                        }
                        if (!achou){
                        System.out.println("Nenhuma tarefa com esse nome encontrada!");
                        }
                    }
                } else if(opcao == 5){
                System.out.println("⭐⭐⭐Tarefas Concluidas⭐⭐⭐");

                    boolean tarefasConcluidas = false;

                    for (Task ficha : minhaLista) {
                        if (ficha.getStatus() == TaskStatus.CONCLUIDA) {
                            ficha.exibirTarefa();
                            System.out.println("-------------------------");
                            tarefasConcluidas = true;
                        }
                    }
                    if (!tarefasConcluidas){
                        System.out.println("Você ainda não concluiu nenhuma tarefa!!");
                    }

                }else if (opcao == 6) {
                    System.out.println("Encerrando sistema... Te vejo logo!");
                } else {
                // Se não for 1, 2, 3, 4, 5 ou 6 ele cai aqui:
                    System.out.println("❌ Opção inválida! Escolha um número de 1 a 6.");
                }
            }
        }
        // Aqui criei um método usando a classe task, usando a classe Task e criando um novo objeto jogando os valores nos parametros que ja estabeleci!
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

