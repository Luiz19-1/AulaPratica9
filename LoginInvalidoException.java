public class LoginInvalidoException extends Exception{

    public LoginInvalidoException(String s){
        super("Senha invalida");
    }
}
