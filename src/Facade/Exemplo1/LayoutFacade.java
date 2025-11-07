package Facade.Exemplo1;

public class LayoutFacade {
    private Header header;
    private Body body;
    private Footer footer;

    public LayoutFacade(Header header, Body body, Footer footer) {
        this.header = header;
        this.body = body;
        this.footer = footer;
    }

    public void montarLayout() {
        header.exibirHeader();
        body.exibirBody();
        footer.exibirFooter();
    }
}
