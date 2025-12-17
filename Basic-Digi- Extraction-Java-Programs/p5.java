class Demo{
public static void main(String [] args){
    int num = 1234;
    int n = num;
    int rem = 0;
    int rev = 0;
     while(n>0){
        rem = n%10;
         if(rem!=0){
        rev = rev*10+rem;
         }
         n = n/10; 
            }
            System.out.print(rev);
         }
       }