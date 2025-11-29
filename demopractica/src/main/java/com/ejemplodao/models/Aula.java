package com.ejemplodao.models;

public class Aula {

    private int codigo;
    private int piso;
    private int pupitres;


    public Aula() {
    }

    public Aula(int codigo, int piso, int pupitres) {
    this.codigo = codigo;
    this.piso = piso;
    this.pupitres = pupitres;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }

    public int getPupitres() {
        return pupitres;
    }

    public void setPupitres(int pupitres) {
        this.pupitres = pupitres;
    }

     @Override
    public String toString() {
        return "Aula{" + "Código=" + codigo + ", piso=" + piso + ", pupitres=" + pupitres + "}";
    }

    
}
