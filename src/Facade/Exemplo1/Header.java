package Facade.Exemplo1;

public class Header {
    private String title, content;

    public Header(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void exibirHeader() {
        System.out.println("--HEADER----------------------");
        System.out.println(this.title);
        System.out.println(this.content);
        System.out.println("------------------------------");
    }
}
