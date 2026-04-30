
package com.example.cliente;

import org.springframework.data.annotation.Id;

public class Cliente {
    @Id
    private String id;
    private String nome;
    private String telefone;
    private String email;
    private boolean termoUso;

    public String getId(){return id;}
    public void setId(String id){this.id=id;}
    public String getNome(){return nome;}
    public void setNome(String nome){this.nome=nome;}
    public String getTelefone(){return telefone;}
    public void setTelefone(String telefone){this.telefone=telefone;}
    public String getEmail(){return email;}
    public void setEmail(String email){this.email=email;}
    public boolean isTermoUso(){return termoUso;}
    public void setTermoUso(boolean termoUso){this.termoUso=termoUso;}
}
