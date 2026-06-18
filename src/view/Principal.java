package view;

import java.util.Random;

import br.com.luisg.filagenerica.Fila;
import controller.OperacaoController;
import model.Cliente;

public class Principal {
	public static void main(String[] args) {
		// Inicializar uma nova fila
		Fila filaLoja = new Fila();
		Random random = new Random();
		OperacaoController controller = new OperacaoController();

		// Insere 20 clientes com suas características
		for (int i = 1; i <= 20; i++) {

			String nome = "Cliente" + i;

			int quantidadePecas = random.nextInt(31) + 20;

			float valorPecas = 5.00f + random.nextFloat() * (100.00f - 5.00f);

			Cliente novoCliente = new Cliente(nome, quantidadePecas, valorPecas);

			filaLoja.insert(novoCliente);
		}

		System.out.println("Fila populada com sucesso! " + filaLoja.size() + " clientes aguardando.");

		controller.caixa(filaLoja);
	}
}