package com.teste2;

    public class CalculadoraMedia {
        public static double calcularMedia(double nota1, double nota2, double nota3) {
            double soma = 0;
            double media = 0;
            int quantidadeNotasValidas = 0;
            
            if (nota1 >= 0 && nota1 <= 10) {
                soma += nota1;
                quantidadeNotasValidas++;
            }
            
            if (nota2 >= 0 && nota2 <= 10) {
                soma += nota2;
                quantidadeNotasValidas++;
            }
            
            if (nota3 >= 0 && nota3 <= 10) {
                soma += nota3;
                quantidadeNotasValidas++;
            }
            
            if (quantidadeNotasValidas > 0) {
                media = soma / quantidadeNotasValidas;
            } else {
                media = 0;
            }
            
            if (media > 7) {
                System.out.println("Aprovado com média " + media);
            } else if (media == 7) {
                System.out.println("Aprovado na média exata");
            } else {
                System.out.println("Reprovado com média " + media);
            }
            
            return media;
        }


        public static void main(String[] args) {
            double media1 = calcularMedia(8, 7, 9);
            System.out.println("Média retornada: " + media1);
            
            System.out.println("\n Teste 2");
            double media2 = calcularMedia(5, 6, 4);
            System.out.println("Média retornada: " + media2);
            
            System.out.println("\n Teste 3");
            double media3 = calcularMedia(7, 7, 7);
            System.out.println("Média retornada: " + media3);
            
            System.out.println("\n Teste com notas inválidas");
            double media4 = calcularMedia(15, 5, -3);
            System.out.println("Média retornada: " + media4);
        }
    }
    

