package com.umc.cadastroalunos.controller;

import com.umc.cadastroalunos.dao.AlunoDAO;
import com.umc.cadastroalunos.model.Aluno;
import java.util.List;
import java.util.Scanner;

public class AlunoController {
    private AlunoDAO dao = new AlunoDAO();
    private Scanner scanner = new Scanner(System.in);

    public void exibirMenu() {
        int opcao = 0;
        while (opcao != 9) {
            System.out.println("\n=== GESTÃO DE ALUNOS ===");
            System.out.println("1. Inserir Aluno");
            System.out.println("2. Listar Alunos (com Média)");
            System.out.println("3. Atualizar Aluno");
            System.out.println("4. Excluir Aluno");
            System.out.println("9. Sair");
            System.out.print("Escolha: ");
            
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Limpar buffer
            } else {
                scanner.next(); continue;
            }

            switch (opcao) {
                case 1 -> inserir();
                case 2 -> listar();
                case 3 -> atualizar();
                case 4 -> excluir();
                case 9 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void inserir() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        System.out.print("Nota 1: ");
        double n1 = scanner.nextDouble();
        System.out.print("Nota 2: ");
        double n2 = scanner.nextDouble();
        
        Aluno a = new Aluno(nome, idade, n1, n2);
        dao.inserir(a);
    }

    private void listar() {
        List<Aluno> alunos = dao.listar();
        System.out.println("\n--- LISTA DE ALUNOS ---");
        for (Aluno a : alunos) {
            System.out.printf("ID: %d | Nome: %s | Idade: %d | Nota1: %.1f | Nota2: %.1f | MÉDIA: %.1f%n",
                    a.getId(), a.getNome(), a.getIdade(), a.getNota1(), a.getNota2(), a.getMedia());
        }
        System.out.println("-----------------------");
    }

    private void atualizar() {
        System.out.print("Digite o ID do aluno para alterar: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 
        
        System.out.print("Novo Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Nova Idade: ");
        int idade = scanner.nextInt();
        System.out.print("Nova Nota 1: ");
        double n1 = scanner.nextDouble();
        System.out.print("Nova Nota 2: ");
        double n2 = scanner.nextDouble();

        Aluno a = new Aluno(nome, idade, n1, n2);
        a.setId(id);
        dao.atualizar(a);
    }

    private void excluir() {
        System.out.print("Digite o ID do aluno para excluir: ");
        int id = scanner.nextInt();
        dao.excluir(id);
    }
}