package com.umc.cadastroalunos.view;


import com.umc.cadastroalunos.controller.AlunoController;



public class Main {
    public static void main(String[] args) {
        AlunoController controller = new AlunoController();
        controller.exibirMenu();
    }
}