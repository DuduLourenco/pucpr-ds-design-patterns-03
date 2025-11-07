package Facade.Exemplo2;

import java.util.ArrayList;

public class ForumManagerPermissions {
    private ArrayList<String> permissoes = new ArrayList<>();

    public ForumManagerPermissions() {
        this.permissoes.add("forum:create");
    }

    public boolean verificarPermissao(String permissao) {
        return permissoes.contains(permissao);
    }
}
