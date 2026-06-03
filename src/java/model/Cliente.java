/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author alunocmc
 */
public class Cliente {
        /**
     * Atributos da classe cliente
     */
    private int id;
    private String nome;
    private String cpf;
    private String email;
    private String tel;
    private String ende;
    private String dtnasc;
    private String status;
    private String sexo;
    private String estcivil;
    
    /**
     * Getters e Setters
     *  
     * @param id
     */
    
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTel(String telefone) {
        this.tel = telefone;
    }

    public void setEnde(String endereco) {
        this.ende = endereco;
    }

    public void setDtnasc(String dtnasc) {
        this.dtnasc = dtnasc;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void setEstadocivil(String estadocivil) {
        this.estcivil = estadocivil;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public String getTel() {
        return tel;
    }

    public String getEnde() {
        return ende;
    }

    public String getDtnasc() {
        return dtnasc;
    }

    public String getStatus() {
        return status;
    }

    public String getSexo() {
        return sexo;
    }

    public String getEstadocivil() {
        return estcivil;
    }
    
    
}

