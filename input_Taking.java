import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
//import java.util.*;
public class Taking_Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//----------------------------------------------------------------------------------------------------------------------

//1.input is given single string and need to convert it in int array

//🔹 Steps to Solve
//Take input as String
//Use split() to break by space
//Convert each element to int
//Store in array

/*
        // Input as string
        String input = sc.nextLine();   // "1 2 3 4 5"

        // Split into string array
        String[] strArr = input.split(" ");

        // Convert to int array
        int[] arr = new int[strArr.length];

        for(int i = 0; i < strArr.length; i++) {
            arr[i] = Integer.parseInt(strArr[i]);
        }

//        // Print array
//        for(int num : arr) {
//            System.out.print(num + " ");
//        }

        System.out.println(Arrays.toString(arr));


 */

//----------------------------------------------------------------------------------------------------------------------

//2.Input is taken as a single string "1,2,3,4" --> Split using comma , Convert into integer array.

        /*

        // Input: "1,2,3,4"
        String line = sc.nextLine();

        // Split by comma
        String[] parts = line.split(",");

        // Convert to int array
        int[] arr = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }

        // Print array
        for (int num : arr) {
            System.out.print(num + " ");
        }

         */

//----------------------------------------------------------------------------------------------------------------------


//3.bracket input [1,2,3,4]

        /*

        // Input: "[1, 2, 3, 4]"
        String input = sc.nextLine();

        // Remove brackets
        input = input.replace("[", "").replace("]", "");

        // Split by comma
        String[] parts = input.split(",");

        // Convert to int array
        int[] arr = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i].trim());
        }

        // Print array
        for (int num : arr) {
            System.out.print(num + " ");
        }

         */

//----------------------------------------------------------------------------------------------------------------------


        //4.You need to print array like: [1, 2, 3, 4]

//        //a.Bracket Output Format
//        int arr[]={1,2,3,4};
//        System.out.print("[");
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]);
//
//            if(i != arr.length-1){
//                System.out.print(", ");
//            }
//        }
//        System.out.print("]");


//        //b.same thing but in context to string
//
//        int arr[]={1,2,3,4};
//        String s="[ ";
//        for(int i=0;i<arr.length;i++){
//            s=s+arr[i];
//
//            if(i != arr.length-1){
//                s=s+", ";
//            }
//        }
//        s=s+" ]";
//        System.out.println(s);



//----------------------------------------------------------------------------------------------------------------------

//        //5.String of Space-Separated Words --> Input looks like: "hello world java coding"
//
//        String input=sc.nextLine();//"hello world java coding"
//        String []arr=input.split(" ");
//        System.out.println(Arrays.toString(arr));//[hello, world, java, coding]


//        //when multiple spaces are there --> use split("\\s+")
//        String input = sc.nextLine();//"   ffggf dggh    dghh     ddf "
//        String[] arr = input.trim().split("\\s+");
//        System.out.println(Arrays.toString(arr));//[ffggf, dggh, dghh, ddf]





//----------------------------------------------------------------------------------------------------------------------

        //6.NQT QS
//        Input: 12.34567 and we need to print specified number of digits after decimal
//        print number up to 3 decimal places(12.346)


//        double num = 12.34567;
//        System.out.printf("%.3f", num);//12.346
//        System.out.println("\n");
//        System.out.printf("%.1f", 3.14159); // 3.1
//        System.out.println("\n");
//        System.out.printf("%.0f", 3.14159); // 3




//----------------------------------------------------------------------------------------------------------------------


        //7

//        String s = "1/2 3/4";
//        String parts[]=s.split(" ");  //parts[]={1/2,3/4}
//
//        String f1[]=parts[0].split("/");//f1[]=}{1,2}
//        String f2[]=parts[1].split("/");
//
//        int a=Integer.parseInt(f1[0]);
//        int b=Integer.parseInt(f1[1]);
//
//
//        int c=Integer.parseInt(f2[0]);
//        int d=Integer.parseInt(f2[1]);
//
//
//        System.out.println(a+" "+b+" "+c+" "+d);




//----------------------------------------------------------------------------------------------------------------------


//        //take fix size array i/p
//
//        int n=sc.nextInt();
//        int arr[]=new int[n];
//        for(int i=0;i<arr.length;i++){
//            arr[i]=sc.nextInt();
//        }
//        System.out.println(Arrays.toString(arr));



//----------------------------------------------------------------------------------------------------------------------


//         //Input is taken as a single string "1 2 3 4"
//        String input=sc.nextLine();
//        String ch[]=input.split(" ");// "1" "2" "3" "4"
//
//        ArrayList<Integer>arr=new ArrayList<>();
//
//        for(String c : ch){
//            int num=Integer.parseInt(c);
//            arr.add(num);
//        }
//
//        System.out.println(arr);



//----------------------------------------------------------------------------------------------------------------------




    }
}
