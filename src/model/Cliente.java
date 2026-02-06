/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import main.Payable;


/**
 *
 * @author ??
 */
public class Cliente extends Persona implements Payable{
    private int memberId;
    private Amount balance;
    
    public static final int MEMBER_ID = 456;
    public static final Amount BALANCE = new Amount(50.00);

    public Cliente(String nombre, int memberId, Amount balance) {
        super(nombre);
        this.memberId = memberId;
        this.balance = balance;
    }

    public int getMemberId() {
        return memberId;
    }

    public Amount getBalance() {
        return balance;
    }

    public void setBalance(Amount balance) {
        this.balance = balance;
    }
    
    public double getPrecio(){
        return BALANCE.getValue();
    }
    
    public boolean pay(Amount amount){
        return (BALANCE.getValue() - amount.getValue()) > 0;
    }
}
