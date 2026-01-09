/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exercicio1;

/**
 *
 * @author F39202
 */
public class ContaBancaria {
    //Atributos
    public String cliente;
    public int num_conta;
    public float saldo;
    
    //Construtor
    public ContaBancaria(){
        
    }
    public ContaBancaria(String nome, int nr_conta, float saldo){
        this.cliente = nome;
        this.num_conta = nr_conta;
        this.saldo = saldo;
    }
    
    //Métodos
    
    public void retirar(float num){
        float saldoAtualizadoRetirado = saldo - num;
        if (saldoAtualizadoRetirado >= 0){
            saldo = saldoAtualizadoRetirado;
            System.out.println("O saldo da conta depois de retirar " + num + "€ é: " + saldo + "€.");
        }else{
            System.out.println("O saldo da conta não pode ficar a negativo!!!");
        }
    }
    
    public void depositar(float num){
        float saldoAtualizado = saldo + num;
        saldo = saldoAtualizado;
        System.out.println("O saldo depois de depositar " + num + "€ " + "é: " + saldo + "€.");
           
    }
    
    public void mostrarDadosConta(){
        System.out.println("Dados da corrente conta:");
        System .out.println("Nome do cliente: " + this.cliente);
        System .out.println("Número de Conta: " + this.num_conta);
        System .out.println("Saldo Corrente: " + this.saldo + "€.");
        
    }

    
}
