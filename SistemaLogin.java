public class SistemaLogin {
    private final String senhaSecreta;

    public SistemaLogin() {
        this.senhaSecreta = "123456";
    }

    public void fazerLogin(String usuario, String senha) throws LoginInvalidoException {
        if (!senha.equals(this.senhaSecreta)) {
            throw new LoginInvalidoException("Senha incorreta!");
        } else{
            System.out.println("Login realizado com sucesso " + usuario);
        }

    }
}

