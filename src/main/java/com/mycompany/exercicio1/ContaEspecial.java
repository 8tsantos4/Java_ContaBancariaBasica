/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exercicio1;

/**
 *
 * @author F39202
 */
public class ContaEspecial extends ContaBancaria{
    //atributos
    
    public float limite;
    
    public ContaEspecial(String nome, int nr_conta, float saldo){
        this.cliente = nome;
        this.num_conta = nr_conta;
        this.saldo = saldo;
    }
    
    //Métodos
    
    public void getLimite(float limite){
        this.limite = (-limite);
    }
    
    public void retirar(float num){
        super.retirar(num);
        float atualizarSaldo = saldo - num;
        if (atualizarSaldo >= limite){
            this.saldo = atualizarSaldo;
            System.out.println("O saldo depois levantar " + num + "€ é: " + this.saldo + "€.");
        }else{
            System.out.println("Não pode ultrapassar o limite de " + limite + "€.");
        }
    }
}
