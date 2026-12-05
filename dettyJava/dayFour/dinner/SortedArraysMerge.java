import java.util.Arrays;

public class SortedArraysMerge {

    public static void main(String[] args) {

        String[] arrayOne = {"bAYO", "two", "Strings", "Kenny", "One"};

        String[] arrayTwo = {"Python", "P", "groundnuts", "cumcumber", "rr"};

        mergeSortedArrays(arrayOne, arrayTwo);
    }

    public static void mergeSortedArrays(String[] arrayOne, String[] arrayTwo) {

    int sortedLength = arrayOne.length + arrayTwo.length;

    String [] mergeSortedArray = new String [sortedLength];
  
    
    boolean pairPassedArrayOne = true;

    for (int index = 1; index < arrayOne.length && pairPassedArrayOne; index++) {
    
        pairPassedArrayOne = false;
    
        for (int innerIndex = 0; innerIndex < arrayOne.length - index ; innerIndex++) {
      
            String temp;
          
            if (arrayOne [innerIndex].length() > arrayOne [innerIndex + 1].length()) {
            
              temp = arrayOne [innerIndex];
              
              arrayOne [innerIndex] = arrayOne [innerIndex + 1];
              
              arrayOne [innerIndex + 1] = temp; 
              
              pairPassedArrayOne = true;
            
                }    
            } 
        }
    
        
        boolean pairPassedArrayTwo = true;
        
        for (int index = 1; index < arrayTwo.length && pairPassedArrayTwo; index++) {
    
          pairPassedArrayTwo = false;
    
          for (int innerIndex = 0; innerIndex < arrayTwo.length - index ; innerIndex++) {
      
            String temp;
            
            if (arrayTwo [innerIndex].length() > arrayTwo [innerIndex + 1].length()) {
          
              temp = arrayTwo [innerIndex];
              
              arrayTwo [innerIndex] = arrayTwo [innerIndex + 1];
              
              arrayTwo [innerIndex + 1] = temp; 
              
              pairPassedArrayTwo = true;
          
            } 
        }  
    }
    
    
        int arrayOneIndex = 0;
        int arrayTwoIndex = 0;
        
        for (int index = 0; index < mergeSortedArray.length; index++) {
            
           switch (index) {
              case 0 -> {
              mergeSortedArray [index] = arrayOne [arrayOneIndex];
              arrayOneIndex++;
              }
              case 1 -> {
              mergeSortedArray [index] = arrayOne [arrayOneIndex];
              arrayOneIndex++;
              }
              case 2 -> {
              mergeSortedArray [index] = arrayOne [arrayOneIndex];
              arrayOneIndex++;
              }
              case 3 -> {
              mergeSortedArray [index] = arrayOne [arrayOneIndex];
              arrayOneIndex++;
              }
              case 4 -> {
              mergeSortedArray [index] = arrayOne [arrayOneIndex];
              }
              case 5 -> {
              mergeSortedArray [index] = arrayTwo [arrayTwoIndex];
              arrayTwoIndex++;
              }
              case 6 -> {
              mergeSortedArray [index] = arrayTwo [arrayTwoIndex];
              arrayTwoIndex++;
              }
              case 7 -> {
              mergeSortedArray [index] = arrayTwo [arrayTwoIndex];
              arrayTwoIndex++;
              }
              case 8 -> {
              mergeSortedArray [index] = arrayTwo [arrayTwoIndex];
              arrayTwoIndex++;
              }
              case 9 -> {
              mergeSortedArray [index] = arrayTwo [arrayTwoIndex];
              }
           }
        }
        

          boolean pairPassedNewArray = true;
                
          for (int index = 1; index < mergeSortedArray.length && pairPassedNewArray; index++) {
    
              pairPassedNewArray = false;
    
              for (int innerIndex = 0; innerIndex < mergeSortedArray.length - index ; innerIndex++) {
      
                String temp;
                
                if (mergeSortedArray [innerIndex].length() > mergeSortedArray [innerIndex + 1].length()) {
              
                    temp = mergeSortedArray [innerIndex];
                    
                    mergeSortedArray [innerIndex] = mergeSortedArray [innerIndex + 1];
                    
                    mergeSortedArray [innerIndex + 1] = temp; 
                    
                    pairPassedNewArray = true;
                }        
            }      
        }
        
        System.out.println(Arrays.toString(mergeSortedArray));
      }
}


