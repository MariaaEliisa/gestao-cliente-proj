
package com.example.termo;

import org.springframework.data.annotation.Id;
import java.util.Date;

public class TermoUso {
    @Id
    private String id;
    private String descricao;
    private Date data;
    private boolean status;

    public String getId(){return id;}
    public void setId(String id){this.id=id;}
    public String getDescricao(){return descricao;}
    public void setDescricao(String descricao){this.descricao=descricao;}
    public Date getData(){return data;}
    public void setData(Date data){this.data=data;}
    public boolean isStatus(){return status;}
    public void setStatus(boolean status){this.status=status;}
}
