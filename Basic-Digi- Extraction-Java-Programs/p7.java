class Demo{
public static void main(String [] args){
    int num = 5678;
    int rem =0;
    int rev =0;
    int last = num%10;
    int n = num;
           while(n>0){
                    rem = n%10;
                    n = n/10;
                     }
           System.out.print("First = "+rem+" , "+"last ="+ last);
         }
       }
   