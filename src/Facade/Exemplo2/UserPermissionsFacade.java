package Facade.Exemplo2;

public class UserPermissionsFacade {
    private GameManagerPermissions gameManagerPermissions;
    private ForumManagerPermissions forumManagerPermissions;
    private AdminPermissions adminPermissions;

    public UserPermissionsFacade(GameManagerPermissions gameManagerPermissions, ForumManagerPermissions forumManagerPermissions, AdminPermissions adminPermissions) {
        this.gameManagerPermissions = gameManagerPermissions;
        this.forumManagerPermissions = forumManagerPermissions;
        this.adminPermissions = adminPermissions;
    }

    public boolean verificarPermissao(String permissao) {
        boolean gmp = gameManagerPermissions.verificarPermissao(permissao);
        boolean fmp = forumManagerPermissions.verificarPermissao(permissao);
        boolean ap = adminPermissions.verificarPermissao(permissao);

        boolean allowed = gmp || fmp || ap;

        if(allowed) {
            System.out.printf("---\nAcesso liberado!\nO usuário tem a permissão '%s'\n---\n", permissao);
        } else {
            System.out.printf("---\nAcesso bloqueado!\nO usuário não tem a permissão '%s'\n---\n", permissao);
        }

        return allowed;
    }
}
