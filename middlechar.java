package _28Demo;

public class middlechar {	    
 public static String getMiddle(String input) {
	        int length = input.length();
	        int middle = length / 2;
	        int i = 0;
	        String result = "";

	        while (i < length) {
	            if ((length % 2 == 0 && (i == middle - 1 || i == middle)) ||
	                (length % 2 != 0 && i == middle)) {
	                result = result + input.charAt(i);
	            }
	            i++;
	        }
	        return result;
	    }

	    public static void main(String[] args) {
	        System.out.println(getMiddle("venky"));
	        System.out.println(getMiddle("vivek"));  
	        System.out.println(getMiddle("ramurajuraogaru"));  
	    }
	}



