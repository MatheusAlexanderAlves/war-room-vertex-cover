package Trabalho01;

import java.util.*;

public class WarRoomVertexCover {

	// Classe para representar uma aresta
	static class Edge {
		int origem;
		int destino;

		Edge(int origem, int destino) {
			this.origem = origem;
			this.destino = destino;
		}
	}

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("=== WAR ROOM - VERTEX COVER ===");

		// Entrada de vértices
		System.out.print("Digite a quantidade de vértices: ");
		int vertices = scanner.nextInt();

		// Entrada de arestas
		System.out.print("Digite a quantidade de arestas: ");
		int arestas = scanner.nextInt();

		List<Edge> grafo = new ArrayList<>();

		System.out.println("\nDigite as conexões (origem destino):");

		for (int i = 0; i < arestas; i++) {

			int origem = scanner.nextInt();
			int destino = scanner.nextInt();

			grafo.add(new Edge(origem, destino));
		}

		// Resolver Vertex Cover
		Set<Integer> cobertura = vertexCover(grafo);

		// Exibir resultado
		System.out.println("\n=== RESULTADO ===");

		System.out.println("Vértices escolhidos:");

		for (int v : cobertura) {
			System.out.println("Vértice " + v);
		}

		System.out.println("\nTamanho da cobertura: " + cobertura.size());

		// Análise de complexidade
		System.out.println("\n=== ANÁLISE DE COMPLEXIDADE ===");
		System.out.println("Algoritmo guloso aproximado.");
		System.out.println("Complexidade de tempo: O(E)");
		System.out.println("Onde E = número de arestas.");

		scanner.close();
	}

	// Algoritmo guloso para Vertex Cover
	public static Set<Integer> vertexCover(List<Edge> grafo) {

		Set<Integer> cobertura = new HashSet<>();

		// Lista auxiliar
		List<Edge> arestasRestantes = new ArrayList<>(grafo);

		while (!arestasRestantes.isEmpty()) {

			// Pega uma aresta qualquer
			Edge aresta = arestasRestantes.get(0);

			int u = aresta.origem;
			int v = aresta.destino;

			// Adiciona os dois vértices
			cobertura.add(u);
			cobertura.add(v);

			// Remove arestas cobertas
			arestasRestantes.removeIf(e -> e.origem == u || e.destino == u || e.origem == v || e.destino == v);
		}

		return cobertura;
	}
}