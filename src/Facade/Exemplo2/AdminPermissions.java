package Facade.Exemplo2;

import java.util.ArrayList;

public class AdminPermissions {
    private ArrayList<String> permissoes = new ArrayList<>();

    public AdminPermissions() {}

    public boolean verificarPermissao(String permissao) {
        return permissoes.contains(permissao);
    }
}
