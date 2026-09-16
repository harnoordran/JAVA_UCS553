// Question 1
public class Lab1{
    static boolean isLeapYear(int year){
        return (year%4 == 0 && year %100 !=0) || (year % 400 == 0);
    }

    public static void main(String[] args){
        int year = 2024;

        if(isLeapYear(year)){
            System.out.println(year + " is a leap year");

        }
        else{
            System.out.println(year + " is not a leap year");
        }
    }
}

// Question 2   
public class Lab1{
    static boolean isAlpha(char ch){
        if((ch >= 'A' && ch <= 'Z' ) || (ch >= 'a' || ch <= 'z')){
            return true;

        }
        else{
            return false;
        }
    }

    public static void main(String[] args){
        char ch = 'G';
        if(isAlpha(ch)){
            System.out.println(ch + " is a character");
        }
        else{
            System.out.println(ch + " is not a character");

        }
    }
}

// Question 3

public class Lab1{

    static int factorial(int num){

        int result = 1;
        for(int i=1;i<=num;i++){
            result = result * i;
        }

        return result;
    }

    public static void main(String[] args){

        int num = 5;

        System.out.println("The factorial of " + num + " is: "+ factorial(num));

    }
}

// Question 4
public class Lab1{
    
    static void fibonaaci(int count){
        int first = 0;
        int second = 1;

        for(int i=1;i<= count;i++){
            System.out.println(first + " ");

            int next = first + second;
            first = second;
            second = next;

        }

        

    }

    public static void main(String[] args){
        fibonaaci(5);
    }
}

// Question 5
public class Lab1{

    static int GCD(int a,int b){

        while(b!=0){
            int temp = b;
            b = a%b;
            a = temp;
        }

        return a;
    }

    public static void main(String[] args){
        int x = 12;
        int y = 18;

        System.out.println("GCD = " + GCD(x,y));
    }
}

// Question 6

public class Lab1{

    static int GCD(int num1, int num2){

        while(num2 != 0){

            int temp = num2;
            num2 = num1 % num2;
            num1 = temp;
        }

        return num1;


    }

    public static void main(String[] args){

        int a = 12;
        int b = 18;
        
        int lcm = (a*b)/GCD(a,b);

        System.out.println("LCM is " + lcm);
    }
}


// Question 7

public class Lab1{

    static int countDigits(int num){
        int count = 0;
        if(num == 0){
            count++;

        }
        else{

            if(num < 0){
                num = -num;
            }
            else{
                while(num!= 0){

                     num = num /10;

                     count++;

                }
               
            }
        }

        return count;
    }

    public static void main(String[] args){

        int num = 879;

        int result = countDigits(num);

        System.out.println("The number of digits in the integer is: " + result);
    }
}


// Question 8

public class Lab1{

    public static void main(String[] args){
        int num = Integer.parseInt(args[0]);

        int rev = 0;

        while(num != 0){

            int rem = num % 10;
            rev = (rev * 10 )+ rem;
            num = num / 10;

        }

        System.out.println("Reverse of this number is: " + rev);
    }
}


// Question 9
public class Lab1{

    public static void main(String[] args){
        int base = Integer.parseInt(args[0]);
        int exp = Integer.parseInt(args[1]);

        int result = 1;
        while(exp != 0){
            exp--;
            result = result*base;

        }

        System.out.println("The power of the number is: " + result);
    }
}

// Question 10

public class Lab1{

    public static void main(String[] args){
        String str = "Harnoor";
        String revStr = "";

        int length = str.length();

        for(int i= length -1;i>=0;i--){
            revStr = revStr + str.charAt(i);


        }

        if(str.toLowerCase().equals(revStr.toLowerCase())){
            System.out.println(str + " is a palindrome");
        }
        else{
            System.out.println(str + " is not a palindrome");
        }


        int num = Integer.parseInt(args[0]);
        int originalNum = num;

        int rev = 0;

        while(num != 0){
            int rem = num % 10;
            rev = rev * 10+rem;
            num = num / 10;
        }

        if(rev == originalNum){
            System.out.println("Input is a palindrome");
        }
        else{
            System.out.println("Input is not a palindrome");
        }
    }
}
