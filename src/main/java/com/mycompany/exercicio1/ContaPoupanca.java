/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exercicio1;

/**
 *
 * @author F39202
 */
public class ContaPoupanca extends ContaBancaria {
    
    public int diaRendimento;
    
    public ContaPoupanca(String nome, int nr_conta, float saldo){
        this.cliente = nome;
        this.num_conta = nr_conta;
        this.saldo = saldo;
    }
    
    //Métodos
    
    public void getDiaRendimento(int num){
        this.diaRendimento = num;
    }
    
    
    public void calcularNovoSaldo(int dia, float num){        
        if (diaRendimento == dia){
            float calcularNovoSaldo = (saldo * num) + saldo;
            saldo = calcularNovoSaldo;
            System.out.println("O saldo da Conta Poupança depois de atualizacao é: " + this.saldo + "€.");
            
        }else{
            System.out.println("Não é dia de cálculo da taxa de rendimento!!!");
        }
    }
    
}
