public class AccessControlSystem {
    public static void main(String[] args) {
        String role = "Manager";  
        int securityClearance = 5;  
        boolean isAdmin = false;  

        if ((role.equals("Manager") && securityClearance >= 5) || isAdmin) {
            System.out.println("Access granted to the restricted area.");
        } else {
            System.out.println("Access denied. You do not meet the required criteria.");
        }
    }
}
