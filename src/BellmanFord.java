public class BellmanFord {

    public static void main(String[] args) {

        int quantidadeVertices = 5;

        int[][] arestas = {

                {0, 1, 5},
                {1, 2, 1},
                {2, 4, 1},
                {4, 3, -1},
                {1, 3, 2}
        };


//        int[][] arestas = {
//
//                {0, 1, 5},
//                {1, 2, 1},
//                {2, 3, -4},
//                {3, 1, 1},
//                {3, 4, 2}
//        };

        int[] menorDistancia = new int[quantidadeVertices];

        for (int indiceVertice = 0; indiceVertice < quantidadeVertices; indiceVertice++) {
            menorDistancia[indiceVertice] = 999999;
        }
        menorDistancia[0] = 0;

        for (int iteracao = 0; iteracao < quantidadeVertices; iteracao++) {

            for (int[] aresta : arestas) {
                int verticeOrigem = aresta[0];
                int verticeDestino = aresta[1];
                int pesoAresta = aresta[2];

                if (menorDistancia[verticeOrigem] != 999999
                        && menorDistancia[verticeOrigem] + pesoAresta
                        < menorDistancia[verticeDestino]) {
                    if (iteracao == quantidadeVertices - 1) {
                        System.out.println("Ciclo negativo encontrado!");
                        return;
                    }
                    menorDistancia[verticeDestino] =
                            menorDistancia[verticeOrigem] + pesoAresta;
                }
            }
        }
        for (int vertice = 0; vertice < quantidadeVertices; vertice++) {
            System.out.println(
                    "Menor distância até o vértice "
                            + vertice
                            + ": "
                            + menorDistancia[vertice]
            );
        }
    }
}