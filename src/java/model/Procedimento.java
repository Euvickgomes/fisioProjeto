package model;

import java.util.ArrayList;
import model.framework.DataAccessObject;

public class Procedimento extends DataAccessObject {
    
    private int id;
    private String nome;
    private String descricao;
    private float preco;
    
    public Procedimento() {
        super("procedimentos");
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public float getPreco() {
        return preco;
    }

    
    public void setId(int id) {
        this.id = id;
        addChange("id", this.id);
    }

    public void setNome(String nome) {
        this.nome = nome;
        addChange("nome", this.nome);
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
        addChange("descricao", this.descricao);
    }

    public void setPreco(float preco) {
        this.preco = preco;
        addChange("preco", this.preco);
    }

    
      
    @Override 
    protected String getWhereClauseForOneEntity() {
        return " id = " + getId();
    }

    @Override
    protected DataAccessObject fill(ArrayList<Object> data) {
        id = (int) data.get(0);
        nome = (String) data.get(1);
        descricao = (String) data.get(2);
        preco = (float) data.get(3);
        
        return this;
    }

    @Override
    protected Procedimento copy() {
        Procedimento cp = new Procedimento();
        
        cp.setId( getId() );
        cp.setNome( getNome() );
        cp.setDescricao(getDescricao());
        cp.setPreco(getPreco());
        
        cp.setNovelEntity(false);
        
        return cp;
    }

    @Override
    public boolean equals(Object obj) {
        if( obj instanceof Procedimento ) {
            Procedimento aux = (Procedimento) obj;
            if( getId() == aux.getId() ) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

}