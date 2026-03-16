/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Cristian
 */
public class NumeroModeloNotas {

    private int Nota;

    public NumeroModeloNotas() {
    }

    public NumeroModeloNotas(int Nota) {

    }

    public int getNota() {
        return Nota;
    }

    public void setNota(int Nota) {
        this.Nota = Nota;
    }

    public String ClasificarNotas() {
        if (this.Nota >= 0 && this.Nota <= 4) {
            return "Nota Insuficiente";
        } else if (this.Nota >= 5 && this.Nota <= 6) {
            return "Nota Suficiente";          
        }else if (this.Nota >= 7 && this.Nota <= 8) {
            return "Nota Bien";
        } else if (this.Nota >= 9 && this.Nota<=10){
            return "Nota Excelente";
        } else{
            return "Nota Incorrecta, Ingrese un valor entre el 0 y el 10";}
        }
        
    }

