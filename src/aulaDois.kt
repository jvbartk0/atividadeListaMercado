val estoque : MutableMap<String, Double> = mutableMapOf<String, Double>(
    "Arroz" to 12.00,
    "Feijão" to 15.00,
    "Suco" to 3.00,
    "Pão" to 4.00,
    )
fun main() {


        println("========Bem Vindo de volta!=========")
        println("------------------------------------")

        while (true) {
        println("        Selecione uma opção:        ")
        println("1. Adicionar mercadorias\n2. Remover mercadorias\n3. Alterar preços\n4. Ver lista\n5. Sair")
        val opcaoSelecionada = readln().toInt()

        when (opcaoSelecionada) {
            1 -> {
                adicionarMercadoria()
            }

            2 -> {
                removerMercadoria()
            }

            3 -> {
                alterarPreco()
            }

            4 -> {
                estoque.forEach { nome, valor ->
                    println("Mercadoria: $nome, Preço: $valor")
                }
            }

            5 -> {
                println("Saindo...")
                break
            }

            else -> {
                println("Opção inválida!")
            }
        }
    }
}

fun adicionarMercadoria(){
    println("====ADICIONAR MERCADORIA====")
    println("Digite o nome do produto que deseja adicionar:")
    val novaMercadoria = readln().toString()
    println("Digite o valor do produto:")
    val valorMercadoria = readln().toDouble()


    estoque[novaMercadoria] = valorMercadoria
    println("A mercadoria " + novaMercadoria + " foi adicionada a lista!")

    estoque.forEach { nome, valor ->
        println("Mercadoria: $nome, Preço: $valor")
    }
}

fun removerMercadoria(){
    println("====REMOVER MERCADORIA====")
    println("Digite o nome do produto que deseja remover:")
    val mercadoriaRemovida = readln().toString()
    estoque.remove(mercadoriaRemovida)
    println("A mercadoria " + mercadoriaRemovida + " foi removida a lista!")

    estoque.forEach { nome, valor ->
        println("Mercadoria: $nome, Preço: $valor")
    }



}
fun alterarPreco(){
    println("====ALTERAR PREÇO====")

    println("Digite o nome do produto que deseja alterar o preço:")
    val novaMercadoria = readln().toString()



    if (estoque.contains(novaMercadoria)){
    println("Digite o valor do produto:")
    val valorMercadoria = readln().toDouble()
    estoque[novaMercadoria] = valorMercadoria
    println("A mercadoria " + novaMercadoria + " teve seu preço alterado para" + valorMercadoria + "!")
    }else{
    println("Essa mercadoria não existe!")
    }

    estoque.forEach { nome, valor ->
        println("Mercadoria: $nome, Preço: $valor")
    }}




