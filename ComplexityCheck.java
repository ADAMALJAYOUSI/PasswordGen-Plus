public class ComplexityCheck {
    
    
    
    public void results(String[] pass) {
     System.out.println("-----------------");
        for (int i = 0; i < pass.length; i++) {
            int score = calculateScore(pass[i]);
            System.out.println("Password " + (i+1) + " Strength: " + score + "%");
        }
    }

   
    private int calculateScore(String password) {
        int score = 0;

       
        score += password.length(); 

        score += calculateChar(password); 

        score += calculateDigit(password)*2; 

        score += calculateSymbol(password)*3; 

        if(calculateCasing(password)){
            score += 24;
        }

        return Math.min(score, 100);
    }
    
    private int calculateDigit(String password){
        int count = 0;
        for(int i =0;i<password.length();i++){
            if(Character.isDigit(password.charAt(i))){
                count ++;
            }
        }
        return count;
    }
    private int calculateSymbol(String password){
        int count = 0;
        for(int i =0;i<password.length();i++){
            if(!Character.isLetter(password.charAt(i)) && !Character.isDigit(password.charAt(i))){
                count ++;
            }
        }
        return count;
    }
    private int calculateChar(String password){
        int count = 0;
        for(int i =0;i<password.length();i++){
            if(Character.isLetter(password.charAt(i))){
                count ++;
            }
        }
        return count;
    }
    private boolean calculateCasing(String password){
        boolean flagUpper = false;
        boolean flagLower = false;
        boolean total = false;
        for(int i =0;i<password.length();i++){
            if(Character.isUpperCase(password.charAt(i))){
                flagUpper = true;

            }else if(Character.isLowerCase(password.charAt(i))){
                flagLower = true; 
                }
            }
            
            if(flagUpper == true && flagLower == true){
                total = true;
            }
            
        
        return total;
    }
    
}
