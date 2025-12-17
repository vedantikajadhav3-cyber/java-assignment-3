import java.util.Scanner;
class Demo{
public static void main(String[]args){
  Scanner sc = new Scanner(System.in);
  int arr[] = new int [4];
  System.out.println("enter array elements :");
  arr[0] = sc.nextInt();
  arr[1] = sc.nextInt();
  arr[2] = sc.nextInt();
  arr[3] = sc.nextInt();
for(int i =0; i< arr.length; i++){ 
  System.out.print(arr[i] + " ");
  }
 }
}