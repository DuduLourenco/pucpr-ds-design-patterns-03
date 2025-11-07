package Facade.Exemplo1;

public class Body {
    private String content;

    public Body(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void exibirBody() {
        System.out.println("--BODY------------------------");
        System.out.println(this.content);
        System.out.println("------------------------------");
    }
}
