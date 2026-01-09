/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio1;

/**
 *
 * @author F39202
 */
public class Conta {

    public static void main(String[] args) {
        
        ContaBancaria conta1 = new ContaBancaria("José", 12341, 245.90f);        
        conta1.depositar(0.10f);
        conta1.retirar(50.0f);
        conta1.mostrarDadosConta();
        System.out.println();
        System.out.println();
        
        
        ContaPoupanca conta2 = new ContaPoupanca("Maria", 3213, 645.84f);
        conta2.getDiaRendimento(2);
        conta2.calcularNovoSaldo(3, 4.2f);
        conta2.calcularNovoSaldo(2, 1.3f);
        conta2.mostrarDadosConta();
        System.out.println();
        System.out.println();
        
        
        ContaEspecial conta3 = new ContaEspecial("António", 2213, 332.54f);
        conta3.getLimite(100f);
        conta3.retirar(200);
        conta3.retirar(600f);
        conta3.mostrarDadosConta();
        System.out.println();
        System.out.println();
        
        
        
        
        
        
    }
}
