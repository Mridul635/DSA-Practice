import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'plusMinus' function below.
     *
     * The function accepts INTEGER_ARRAY arr as parameter.
     */

    public static void plusMinus(List<Integer> arr) {
    // Write your code here
int count1=0;
int count2=0;
int count3=0;
for (int i=0;i<arr.size();i++){
    if(arr.get(i)<0){
        count1++;
    }
    if(arr.get(i)>0){
        count2++;
    }
    if(arr.get(i)==0){
        count3++;
    }
}
double a=(double) count1/arr.size();
double b=(double) count2/arr.size();
double c=(double) count3/arr.size();
System.out.println(b);
System.out.println(a);
System.out.println(c);
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        Result.plusMinus(arr);

        bufferedReader.close();
    }
}
