import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception { 
   
    int passwordType = userInput1();
    int[] passwordLengthTester = userInput2();
    int passwordLength;

    if (passwordLengthTester[0] != 0) {
        passwordLength = passwordLengthTester[0];
    } else {
        passwordLength = passwordLengthTester[1];
    }

    String pass[] = new String[5];
    Password p = new Password();
    ComplexityCheck cc = new ComplexityCheck();

    //generates 5 random passwords by using the Generator in password class
    for(int i =0;i<5;i++){
        pass[i] = p.Generator(passwordType,passwordLength);
        System.out.println("Password "+(i+1)+ ":" +  pass[i]);
    }
    cc.results(pass);
    
    
    //passwordType
    }public static int userInput1(){
       
       //prompting the user to select password type
        System.out.println("Type '1' if you want just numbers for password.");
        System.out.println("Type '2' if you want letters/special characters for password."); 
       
        Scanner input = new Scanner(System.in); 
       int userInput = 0; 
       int flag = 0;
       do{
            userInput = input.nextInt();
            if(userInput != 1 && userInput != 2){
                System.out.println("Please try again.");
            }else{
                flag = 1;
            }
       }while(flag != 1);
       return userInput;
    }


//passwordLength
    public static int[] userInput2(){

        //prompting the user to select password length
        System.out.println("Select your desired password length:");
        System.out.println("Type: '8' , '12' , '16' or '0'(Custom)");

        Scanner input = new Scanner(System.in);
        int userInput = 0;
        int userInput2 =0;
        int flag = 0;
        
       do{
            userInput = input.nextInt();
            if(userInput != 8 && userInput != 12 && userInput != 16 && userInput != 0){
                System.out.println("Please try again.");
            }else{
                flag = 1;
            }
       }while(flag != 1);

        //if custom length, prompts user to insert custom password length

       if(userInput == 0){
            System.out.println("Type your custom password length: ");
            do{
            userInput2 = input.nextInt();
            if(userInput2 > 0 && userInput2 <= 20){
                System.out.println("Please try again.");
            }else{
                flag = 1;
            }
       }while(flag != 1);
            
       }
       if(userInput == 8 || userInput == 12 || userInput == 16){ 
        return new int[] {userInput};
       }else
        return new int[] {userInput,userInput2};
       }
    }

