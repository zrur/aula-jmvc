package br.com.fiap.spring.mvc.entity;

public enum Categoria {
    TERROR(),
    ROMANCE(),
    COMEDIA(),
    FICCAO(),
    SUSPENSE(),
    FANTASIA(),
    BIOGRAFIA(),
    TECNOLOGIA();

    private String descricao;

    Categoria(String descricao){
        this   .descricao = descricao;
    }
    public String getDescricao(){
        return descricao;
    }
}
