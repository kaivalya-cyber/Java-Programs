public class ArrayProblem {

   
    public boolean has77(int[] nums) {
    
		for (int i = 0; i < nums.length - 1; i++) {
		 
		 if (nums[i] == 7 && nums[i+1] == 7) {
		  
		  return true; 
		 
	      }
        }
        
         for (int i = 0; i < nums.length - 2; i++) {
         
               if (nums[i] == 7 && nums[i+2] == 7) {
                return true;
                
           }
        }
        
          return false;
   }


    public int sum13(int[] nums) {
        int sum = 0;
        
         if (nums.length == 0) {
            return 0;
        }
        
        
           for (int i = 0; i < nums.length; i++) {
            
            if (nums[i] == 13) {
                
                if (i + 1 < nums.length) {
                    i++;
                }
                continue; 
            }
           
            sum += nums[i];
        }

        return sum; // Return the calculated sum
    }

    public static void main(String[] args) {
        ArrayProblems solver = new ArrayProblems(); 
        
        System.out.println("--- Testing has77 ---");
        System.out.println("has77([1, 7, 7]) → " + solver.has77(new int[]{1, 7, 7}));         // T
        System.out.println("has77([1, 7, 1, 7]) → " + solver.has77(new int[]{1, 7, 1, 7}));     // F
        System.out.println("has77([1, 7, 1, 1, 7]) → " + solver.has77(new int[]{1, 7, 1, 1, 7})); // F
        System.out.println("has77([7, 7, 1, 2]) → " + solver.has77(new int[]{7, 7, 1, 2}));     // T
        System.out.println("has77([7, 1, 7, 1]) → " + solver.has77(new int[]{7, 1, 7, 1}));     // T
        System.out.println("has77([1, 2, 3, 4]) → " + solver.has77(new int[]{1, 2, 3, 4}));     // F
        System.out.println("has77([]) → " + solver.has77(new int[]{}));                     // F
        System.out.println("has77([7]) → " + solver.has77(new int[]{7}));                   // F
        System.out.println("has77([7, 1]) → " + solver.has77(new int[]{7, 1}));             // F
        System.out.println("has77([1, 7]) → " + solver.has77(new int[]{1, 7}));             // F
        
         System.out.println("\n--- Testing sum13 ---");
        
        System.out.println("sum13([1, 2, 2, 1]) → " + solver.sum13(new int[]{1, 2, 2, 1}));       
        System.out.println("sum13([1, 1]) → " + solver.sum13(new int[]{1, 1}));                   
        System.out.println("sum13([1, 2, 2, 1, 13]) → " + solver.sum13(new int[]{1, 2, 2, 1, 13})); 
        System.out.println("sum13([13, 1, 2, 13, 2, 1, 13]) → " + solver.sum13(new int[]{13, 1, 2, 13, 2, 1, 13})); 
        System.out.println("sum13([]) → " + solver.sum13(new int[]{}));                            
        System.out.println("sum13([13]) → " + solver.sum13(new int[]{13}));                        
        System.out.println("sum13([13, 1]) → " + solver.sum13(new int[]{13, 1}));                  
        System.out.println("sum13([5, 13, 2, 3]) → " + solver.sum13(new int[]{5, 13, 2, 3}));      
        System.out.println("sum13([13, 0, 13]) → " + solver.sum13(new int[]{13, 0, 13}));          
    }
}

