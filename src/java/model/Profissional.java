package model;

import java.util.ArrayList;
import model.framework.DataAccessObject;

public class Profissional extends DataAccessObject {
    
    private int id;
    private String nome;
    private String especialidade;
    private String crefito;
    private String telefone;
    private String email;
    
    public Profissional() {
        super("profissionais");
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public String getCrefito() {
        return crefito;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    
    public void setId(int id) {
        this.id = id;
        addChange("id", this.id);
    }

    public void setNome(String nome) {
        this.nome = nome;
        addChange("nome", this.nome);
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
        addChange("especialidade", this.especialidade);
    }

    public void setCrefito(String crefito) {
        this.crefito = crefito;
        addChange("crefito", this.crefito);
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
        addChange("telefone", this.telefone);
    }

    public void setEmail(String email) {
        this.email = email;
        addChange("email", this.email);
    }

    
    
    
    @Override 
    protected String getWhereClauseForOneEntity() {
        return " id = " + getId();
    }

    @Override
    protected DataAccessObject fill(ArrayList<Object> data) {
        id = (int) data.get(0);
        nome = (String) data.get(1);
        especialidade = (String) data.get(2);
        crefito = (String) data.get(3);
        telefone = (String) data.get(4);        
        email = (String) data.get(5);
        
        return this;
    }

    @Override
    protected Profissional copy() {
        Profissional cp = new Profissional();
        
        cp.setId( getId() );
        cp.setNome( getNome() );
        cp.setEspecialidade(getEspecialidade());
        cp.setCrefito(getCrefito());
        cp.setTelefone(getTelefone());
        cp.setEmail(getEmail());
        
        cp.setNovelEntity(false);
        
        return cp;
    }

    @Override
    public boolean equals(Object obj) {
        if( obj instanceof Profissional ) {
            Profissional aux = (Profissional) obj;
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