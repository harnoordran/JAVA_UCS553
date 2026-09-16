import java.util.Scanner;
class InvalidUsernameException extends Exception{

    public InvalidUsernameException(String msg){

        super(msg);
    }
}

class InvalidPasswordException extends Exception{

    public InvalidPasswordException(String msg){
    super(msg);

    }
}
class AccountLockedException extends Exception{
    public AccountLockedException(String msg){
    super(msg);

    }
}

class Login{

    private String username = "abc";
    private String password = "123";

    private int failedAttempts = 0;

    private int maxAttempts = 3;

    private boolean locked = false;

    private void checkAttempts() {

    if (failedAttempts >= maxAttempts) {
        locked = true;
    }
}

    public void login(String usr, String pwd) throws InvalidUsernameException, InvalidPasswordException, AccountLockedException{

        if(this.locked){
            throw new AccountLockedException("Account is locked. Too many failed attempts");
        }

        if(!username.equals(usr)){
            failedAttempts++;
            checkAttempts();

            throw new InvalidUsernameException("Invalid Username!");
        }

        if(!password.equals(pwd)){
            failedAttempts++;
            checkAttempts();

            throw new InvalidPasswordException("Invalid Password!");
        }

        System.out.println("Login successful!");
    }
}

class LoginDemo{


    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        Login obj = new Login();
        String usr;
        String pwd;

        for(int i=1;i<=10;i++){
            System.out.println("Enter the Username: ");
        usr = sc.nextLine();

        System.out.println("Enter the Password: ");
        pwd = sc.nextLine();

        try{
            obj.login(usr,pwd);
        }

        catch(InvalidUsernameException e){
            System.out.println("Invalid Username :" + e.getMessage());
        }
        catch (InvalidPasswordException e) {

            System.out.println(
                "Password Error: " + e.getMessage()
            );
        }
        catch (AccountLockedException e) {

            System.out.println(
                "Account Error: " + e.getMessage()
            );
                break;
        }

        }
        

    }





}
