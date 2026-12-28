package array;

public class Frequency {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 1, 4, 2};

        boolean[] visited = new boolean[arr.length];  //initial new boolean size is y and value become a false it means not visited yet  //it create new array and it initialize with false value

        for(int i=0; i<arr.length; i++) {
        	
        	  if(visited[i]) {
        		  
        		  continue;
        	
                                              	//if visited is true then goes to next element and if it is not visited then it will go to next line and check the frequency of that element
            }

            int count = 1;          //we initialize count 1 because element is at least once in the array

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(arr[i] + " occurs in array : " + count + " times");
        }
    }
}
