class Demo{
public static void main(String[]args){
  int arr[] = {1,20,5,7};
  int small = arr[0];
  for(int i = 0; i < arr.length; i++){
     if(arr[i]< small){
        small = arr[i];
   }  
  }
  System.out.println(small);
 }
}