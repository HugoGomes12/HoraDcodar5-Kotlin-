/* */
import java.text.SimpleDateFormat
import java.util.Date

//Data e hora
var formato = SimpleDateFormat("dd/MM/yyyy  HH:mm:ss")
val dataHora = formato.format(Date())

// variaveis globais
var nome = ""
val extrato_lista = mutableListOf<Double>()
val senha_correta = 3589
var saldo = 0.0

val lista_depoistos = mutableListOf<Double>()
val lista_saque = mutableListOf<Double>()


// Principais funcções
fun  saldo_atual(){
    val valor_saldo_final = lista_depoistos.sum() - lista_saque.sum()
    print("\nSeu saldo atual é de R$: ${valor_saldo_final} \n")
}

fun extrato() {
    if (extrato_lista.size == 0) {
        print("\nNenhuma movimentação foi realizada\n")
    }
    else {
        for (i in extrato_lista) {
            println("transação: $i \n")
        }
    }
}

fun saque(){
    print("\ninforme o valor para saque: R$ ")
    val valor = readln().toDouble()
    if (valor > 0 && valor <= saldo) {
//        var total = saldo - valor
        extrato_lista.add(valor)
        lista_saque.add(valor)
        print("\nSaque: -R$ ${valor}  \n" )
        print("\n Saque feito em: ${dataHora}")
    }
    else if (validar_senha() == false) {
        print("\nOperação não autorizada\n")
    }
}

fun deposito(){
    print("Informe o valor para depósito: R$ ")
    val valor_deposito = readln().toDouble()
    if (valor_deposito > 0) {
        var total_deposito = saldo + valor_deposito
        saldo = total_deposito
        extrato_lista.add(total_deposito)
        lista_depoistos.add(valor_deposito)
        print("\n Depósito: +R$ ${valor_deposito} | depoito realizado com sucesso !\n")
        print("\n Depósito feito em: ${dataHora}")
    }
    else{
        print("\n Operação não autorizada\n ")
    }
}

fun transferencia() {
    print("Informe o número da conta destino: ")
    val conta_destino = readln().toInt()
    print("Informe o valor da tranferência: R$ ")
    val valor_transferencia = readln().toDouble()
    print("Informe o valor da transferencia: R$ ")

    if (valor_transferencia > 0 && valor_transferencia <= saldo){
        val total_transferencia = saldo - valor_transferencia
        extrato_lista.add(total_transferencia)
        lista_saque.add(valor_transferencia)
        print("Trnaferência: -R$ ${valor_transferencia} | Conta destino ${conta_destino} ")
        print("\nTransferencia realizada com sucesso\n ")
        print("Transferencia feita em: ${dataHora}")
    }
    else{
        print("Operação não autorizada")
    }
}

fun sair(){
    print("\n ${nome}, foi um prazer ter você aqui!\n ")
}


// funções suporte
fun nome_usuario(nome: String) {
    print("\n Olá ${nome} é um prazer ter você por aqui! \n")
}
fun validar_senha(): Boolean {
    print("Informe a senha: ")
    val senha = readln().toInt()

    if (senha == senha_correta) {
        return true
    }
    else{
        return false
    }
}
fun erro() {
    print("Opção invalida!, por favor, informe um número entre 1 e 6.")
    inicio()
}

// Script principal
fun inicio () {

    print( "\n======= MENU PRINCIPAL =======\n" +
            "\n1 ---> Saldo" +
            "\n2 ---> Extrato" +
            "\n3 ---> Saque" +
            "\n4 ---> Depósito" +
            "\n5 ---> Transferência" +
            "\n6 ---> Sair\n "
            + "=============================== \n")

    print("\nPor favor, informe um número entre 1 a 4: ")
    val opcao = readln().toInt()

    when (opcao) {
        1 -> {
            if (validar_senha() == true) {
                saldo_atual()
            }
            inicio()
        }
        2 -> {
            if (validar_senha() == true) {
                print("\n =====  EXTRATO BANCÁRIO =====\n")
                extrato()
            }
            inicio()
        }
        3 -> {
            if (validar_senha() == true) {
                print("\n ===== SAQUE =====")
                saque()
            }
            inicio()
        }
        4 -> {
            deposito()
            inicio()
            }

        5 -> {
            if (validar_senha() == true) {
                transferencia()
                inicio()
            }
          }
        6 -> {
            sair()
        }
        else -> erro()
    }
}
fun main() {

    print("\n =============== Bem vindo ao sistema bancario! ============== \n")

    print("\n Qual é seu nome: ")
    nome = readln()

    nome_usuario(nome) // Chama a função nome_usuario
    inicio()
}