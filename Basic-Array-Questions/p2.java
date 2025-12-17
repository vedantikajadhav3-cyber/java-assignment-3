class Demo{
 public static void main(){
  int arr[] = {10,20,5,7};
  int grt = 0;
  for(int i = 0; i < arr.length; i++){
     if(arr[i]>grt){
        grt = arr[i];
   }  
  }
  System.out.println(grt);
 }
}