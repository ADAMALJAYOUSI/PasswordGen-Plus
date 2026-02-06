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

       
        if (password.length() >= 8) {
            score += 25;
        }
        if (password.length() >= 16) {
            score += 10; 
        }

       
        if (password.matches(".*[0-9].*")) {
            score += 25;
        }

        
        if (password.matches(".*[!@#$%^&*].*")) {
            score += 25;
        }

        
        if (password.matches(".*[A-Z].*")) {
            score += 25;
        }

        return Math.min(score, 100);
    }
}