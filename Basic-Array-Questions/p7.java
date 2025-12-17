import java.util.Scanner;
class Demo{
public static void main(String[]args){
   Scanner sc = new Scanner(System.in);
   int arr[] = {10,20,30,40};
   System.out.println("enter element to search :");
   int search = sc.nextInt();
   Boolean isfound = false;
    for(int i = 0; i < arr.length; i++){
     if(search==arr[i]){
         isfound = true;
         break;  
        }   
     }if(isfound){
      System.out.println("found");
   }else{
      System.out.println("not found");
     }
   }
}