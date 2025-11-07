package Facade.Exemplo2;

import java.util.ArrayList;

public class GameManagerPermissions {
    private ArrayList<String> permissoes = new ArrayList<>();

    public GameManagerPermissions() {
        this.permissoes.add("game:create");
        this.permissoes.add("game:update");
        this.permissoes.add("game:get");
        this.permissoes.add("game:delete");
    }

    public boolean verificarPermissao(String permissao) {
        return permissoes.contains(permissao);
    }
}
