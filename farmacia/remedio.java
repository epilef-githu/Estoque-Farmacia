package farmacia;
public class remedio { private String codigo;
    private String nome;
    private String lote;
    private int quantidade;
    private double preco;

    public remedio(
        String codigo,
        String nome,
        String lote,
        int quantidade,
        double preco)

        {
        this.codigo = codigo;
        this.nome = nome;
        this.lote = lote;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    // Getters: Os getters são métodos públicos usados para LER o valor de um atributo privado da classe.
    public String getCodigo()     { return codigo; }
    public String getNome()       { return nome; }
    public String getLote()       { return lote; }
    public int getQuantidade()    { return quantidade; }
    public double getPreco()      { return preco; }

    // Setters :Os setters são métodos públicos usados para ALTERAR o valor de um atributo privado da classe.
    public void setCodigo(String codigo)       { this.codigo = codigo; }
    public void setNome(String nome)           { this.nome = nome; }
    public void setLote(String lote)           { this.lote = lote; }
    public void setQuantidade(int quantidade)  { this.quantidade = quantidade; }
    public void setPreco(double preco)         { this.preco = preco; }

    // @Override é uma anotação do Java. Anotações são "etiquetas" que você coloca antes de métodos/classes para dar informações extras ao compilador.
    // Ela não muda o funcionamento do programa em si — serve como uma verificação de segurança para o compilador.
    @Override
    public String toString() {
        return String.format(
            "Código: %s | Nome: %s | Lote: %s | Qtd: %d | Preço: R$ %.2f",
            codigo, nome, lote, quantidade, preco
        );
    }    
}
