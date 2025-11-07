package Facade.Exemplo1;

public class Footer {
    private String content;

    public Footer(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void exibirFooter() {
        System.out.println("--FOOTER----------------------");
        System.out.println(this.content);
        System.out.println("------------------------------");
    }
}
