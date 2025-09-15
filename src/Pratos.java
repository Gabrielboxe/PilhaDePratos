public class Pratos {
    private int id;
    private CorPrato cor;

    public Pratos(int id, CorPrato cor) {
        this.id = id;
        this.cor = cor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public CorPrato getCor() {
        return cor;
    }

    @Override
    public String toString() {
        return "Prato [id= "+ id +", cor = "+cor.name() + "]";
    }
}
