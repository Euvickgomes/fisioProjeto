package model;

import java.util.ArrayList;
import model.framework.DataAccessObject;

public class Paciente extends DataAccessObject {
    
    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String nascimento;
    private String email;
    private String endereco;

    
    public Paciente() {
        super("pacientes");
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

    public String getTelefone() {
        return telefone;
    }

    public String getNascimento() {
        return nascimento;
    }

    public String getEmail() {
        return email;
    }

    public String getEndereco() {
        return endereco;
    }
    

    
    public void setId(int id) {
        this.id = id;
        addChange("id", this.id);
    }

    public void setNome(String nome) {
        this.nome = nome;
        addChange("nome", this.nome);
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
        addChange("cpf", this.cpf);
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
        addChange("telefone", this.telefone);
    }

    public void setNascimento(String nascimento) {
        this.nascimento = nascimento;
        addChange("nascimento", this.nascimento);
    }

    public void setEmail(String email) {
        this.email = email;
        addChange("email", this.email);
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
        addChange("endereco", this.endereco);
    }
    
    
    
    @Override 
    protected String getWhereClauseForOneEntity() {
        return " id = " + getId();
    }

    @Override
    protected DataAccessObject fill(ArrayList<Object> data) {
        id = (int) data.get(0);
        nome = (String) data.get(1);
        cpf = (String) data.get(2);
        telefone = (String) data.get(3);
        
        if( data.get(4) != null ) {
            nascimento = data.get(4).toString();
        } else {
            nascimento = null;
        }
        
        email = (String) data.get(5);
        endereco = (String) data.get(6);
        
        return this;
    }

    @Override
    protected Paciente copy() {
        Paciente cp = new Paciente();
        
        cp.setId( getId() );
        cp.setNome( getNome() );
        cp.setCpf(getCpf());
        cp.setTelefone(getTelefone());
        cp.setNascimento(getNascimento());
        cp.setEmail(getEmail());
        cp.setEndereco(getEndereco());
        
        cp.setNovelEntity(false);
        
        return cp;
    }

    @Override
    public boolean equals(Object obj) {
        if( obj instanceof Paciente ) {
            Paciente aux = (Paciente) obj;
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