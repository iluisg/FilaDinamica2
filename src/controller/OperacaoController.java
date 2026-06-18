package controller;

import model.Cliente;
import br.com.luisg.filagenerica.Fila;


public class OperacaoController {

    public void caixa(Fila fila) {
       
        if (fila.isEmpty()) {
            System.out.println("O caixa está aberto, mas não há clientes na fila.");
            return;
        }

        System.out.println("=== INICIANDO PROCESSAMENTO DO CAIXA ===\n");

      
        while (!fila.isEmpty()) {
            try {
                
                Cliente clienteAtual = (Cliente) fila.remove();

             
                float valorTotal = clienteAtual.quantidadePecas * clienteAtual.valorPecas;

                System.out.printf("Cliente: %s | Total da Compra: R$ %.2f\n", clienteAtual.nome, valorTotal);
                System.out.println("------------------------------------------");
                
            } catch (Exception e) {
                System.out.println("Erro ao processar cliente: " + e.getMessage());
            }
        }
        
        System.out.println("\n TODOS OS CLIENTES FORAM ATENDIDOS!");
    }
}