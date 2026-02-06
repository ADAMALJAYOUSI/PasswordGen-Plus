import java.util.Random;
public class Password {
    private Random rand;
    private String numbers = "0123456789";
    private String mixed = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
   
    
    
    public Password(){
       this.rand = new Random();
    
}public String Generator (int passwordType, int passwordLength){
    String pool;
    if (passwordType == 1){     
        pool = numbers;
    }else{
        pool = mixed;
    }

    StringBuilder Password = new StringBuilder();
    
    for(int i=0;i<passwordLength;i++){
        
        //gets a random index position from the entire pool
        int index = rand.nextInt(pool.length());
        
        //uses the character at that position to add to the string
        Password.append(pool.charAt(index));
       
   
    }
    return Password.toString();
}
}
